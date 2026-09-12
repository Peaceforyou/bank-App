package com.sorokin.client_processing.DTO;

import com.sorokin.client_processing.models.Product;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductResponse {

    private Product product;
    private String errorMessage;
}
