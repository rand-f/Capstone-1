package com.example.amazonclone.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {

    @NotEmpty(message = "product ID can not be empty")
    private String id;

    @NotEmpty(message = "product name can not be empty")
    @Size(min = 4,message = "product name must be more than 3 characters")
    private String name;

    @NotNull(message = "Product price can not be empty")
    @Positive(message = "Product price must be positive")
    private Double price;

    @NotEmpty(message = "Product category can not be empty")
    private String categoryID;
}
