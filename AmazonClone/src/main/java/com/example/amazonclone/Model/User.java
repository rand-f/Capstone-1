package com.example.amazonclone.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {

    @NotEmpty(message = "User ID can not be empty")
    private String id;

    @NotEmpty(message = "User name can not be empty")
    @Size(min = 6,message = "User name must be more than 5 characters")
    private String UserName;

    @NotEmpty(message = "Password can not be empty")
    @Pattern(regexp = "^[A-Za-z0-9]{7,}$", message = "password must be 6 length and contains digits and characters")
    private String password;

    @NotEmpty(message = "Email can not be empty")
    @Email(message = "Must be a valid email")
    private String email;

    @NotEmpty(message = "Role can not be empty")
    @Pattern(regexp = "^(Admin|Customer)$", message = "role must be Admin or Customer")
    private String role;

    @NotNull(message = "Balance can not be empty")
    @Positive(message = "Balance must be positive")
    private Double Balance;
}
