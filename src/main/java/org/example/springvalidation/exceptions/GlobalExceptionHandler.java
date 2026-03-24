package org.example.springvalidation.exceptions;

import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {


    //Für @Valid Validierungsfehler
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        Map<String, String> errors = ex.getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> {

                    // Ist der Error ein FieldError oder kann auf ihn gecastet werden?
                    String field = error instanceof FieldError fieldError
                            //DANN lesen wir den Feldnamen aus
                            ? fieldError.getField()
                            //Sonst behelfen wir uns mit dem Object name.
                            : error.getObjectName();

                    return new ValidationError(field, error.getDefaultMessage());
                })
                //Wir "sammeln" alle Daten in einer Map und fassen alle Fehlermeldungen für ein Feld zusammen
                //so vermeiden wir z. B. 2 Fehlermeldungen für firstName, sondern zeigen nur einen an.
                .collect(Collectors.toMap(
                        ValidationError::field,
                        ValidationError::message,
                        (message1, message2) -> message1
                ));

        return buildErrorResponse(errors);
    }

    //Für @Validate Validierungsfehler
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Object> handleConstraintViolationException(
            ConstraintViolationException ex) {

        Map<String, String> errors = ex.getConstraintViolations()
                .stream()
                .map(violation -> {

                    String field = extractFieldName(violation.getPropertyPath());
                    return new ValidationError(field, violation.getMessage());
                })
                .collect(Collectors.toMap(
                        ValidationError::field,
                        ValidationError::message,
                        (message1, message2) -> message1
                ));

        return buildErrorResponse(errors);
    }

    //Eine Hilfsmethode zum Aufbau einer identischen Response
    private ResponseEntity<Object> buildErrorResponse(Map<String, String> errors) {
        return new ResponseEntity<>(
                new ErrorResponse(errors, Instant.now()),
                HttpStatus.BAD_REQUEST
        );
    }

    // Hilfsmethode um duplizierten Code zu vermeiden
    private String extractFieldName(Path path) {
        String field = null;
        for (Path.Node node : path) {
            field = node.getName();
        }
        return field;
    }
}