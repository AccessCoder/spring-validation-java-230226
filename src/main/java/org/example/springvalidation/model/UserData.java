package org.example.springvalidation.model;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserData {

    @NotEmpty(message = "firstName can not be empty or null")
    @Size(min = 2, max = 30, message = "The length of the firstName should  be between 2 and 30")
    private String firstName;

    @NotEmpty(message = "lastName can not be empty or null")
    @Size(min = 2, max = 30, message = "The length of the lastName should  be between 2 and 30")
    private String lastName;

    @NotEmpty(message = "email can not be empty or null")
    @Email(message = "Email should be in a valid format")
    private String email;

    @Pattern(regexp = "[0-9]{10}", message = "Mobile Number need to have 10 digits")
    private String mobileNumber;
}
