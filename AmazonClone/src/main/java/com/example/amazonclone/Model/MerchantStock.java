package com.example.amazonclone.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {

    @NotEmpty(message = "Merchant Stock ID can not be empty")
    private String id;

    @NotEmpty(message = "Product ID can not be empty")
    private String productId;

    @NotEmpty(message = "Merchant ID can not be empty")
    private String MerchantId;

    @NotNull(message = "Stock can not be empty")
    private Integer stock=10;

}
