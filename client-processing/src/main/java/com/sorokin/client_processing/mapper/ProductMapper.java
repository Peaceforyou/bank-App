package com.sorokin.client_processing.mapper;

import com.sorokin.client_processing.DTO.ProductResponse;
import com.sorokin.client_processing.models.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductResponse mapToProductResponse(Product entity);
}
