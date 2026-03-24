package org.example.springvalidation.exceptions;


public record ValidationError(String field, String message){
}
