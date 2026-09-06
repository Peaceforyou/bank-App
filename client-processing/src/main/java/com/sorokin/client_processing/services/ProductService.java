package com.sorokin.client_processing.services;

import com.sorokin.client_processing.DTO.ProductAddRequest;
import com.sorokin.client_processing.DTO.ProductResponse;
import com.sorokin.client_processing.config.MessageTemplates;
import com.sorokin.client_processing.mapper.ProductMapper;
import com.sorokin.client_processing.models.Product;
import com.sorokin.client_processing.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final MessageTemplates messageTemplates;

    @Transactional
    public ProductResponse save(ProductAddRequest request) {
        ProductResponse productResponse = null;
        try {
            var product = buildProduct(request);
            if (!productRepository.existsByName(product.getName())) {
                productResponse = productMapper.mapToProductResponse(productRepository.save(product));
            } else productResponse = ProductResponse.builder().errorMessage("Product already exists").build();

        } catch (Exception e) {
            log.error("Error while saving to database: {}", e.getMessage());
            productResponse = ProductResponse.builder().errorMessage(e.getMessage()).build();
        }
        return productResponse;
    }

    @Transactional
    public ProductResponse remove(Long id) {
        ProductResponse productResponse = new ProductResponse();
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
        } else productResponse.setErrorMessage(messageTemplates.get("product-was-not-found"));
        return productResponse;
    }

    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream().map(productMapper::mapToProductResponse).toList();
    }


    public ProductResponse find(Long id) {
        var product = productRepository.findById(id);
        return product.isPresent() ? productMapper.mapToProductResponse(product.get()) : buildErrorMessage("product-was-not-found");
    }

    @Transactional
    public ProductResponse update(Long id, String newName) {
        var product = productRepository.findById(id);
        if (product.isPresent()) {
            product.get().setName(newName);
            return productMapper.mapToProductResponse(productRepository.save(product.get()));
        }
        return buildErrorMessage("product-was-not-found");
    }

    private Product buildProduct(ProductAddRequest request) {
        return Product.builder()
                .key(request.getKey())
                .name(request.getName())
                .build();
    }

    private ProductResponse buildErrorMessage(String message) {
        return ProductResponse.builder().errorMessage(messageTemplates.get(message)).build();
    }
}
