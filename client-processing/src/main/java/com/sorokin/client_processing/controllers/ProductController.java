package com.sorokin.client_processing.controllers;

import com.sorokin.client_processing.DTO.ClientProductOpenRequest;
import com.sorokin.client_processing.DTO.ProductAddRequest;
import com.sorokin.client_processing.DTO.ProductResponse;
import com.sorokin.client_processing.config.MessageTemplates;
import com.sorokin.client_processing.exceptions.ClientProductException;
import com.sorokin.client_processing.exceptions.ProductNotFoundException;
import com.sorokin.client_processing.services.ClientProductService;
import com.sorokin.client_processing.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ClientProductService clientProductService;
    private final MessageTemplates messageTemplates;

    @GetMapping()
    public ResponseEntity<List<ProductResponse>> products() {
        return ResponseEntity.ok(productService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> findOneProduct(@PathVariable Long id) {
        var product = productService.find(id);
        return product.getErrorMessage() == null ? ResponseEntity.ok().body(product)
                : ResponseEntity.status(HttpStatus.NO_CONTENT).body(product);
    }

    @PostMapping()
    public ResponseEntity<ProductResponse> addProduct(@RequestBody ProductAddRequest request) {
        var product = productService.save(request);
        return product.getErrorMessage() == null ? ResponseEntity.ok().body(product)
                : ResponseEntity.status(HttpStatus.CONFLICT).body(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProductResponse> deleteProduct(@PathVariable Long id) {
        var product = productService.remove(id);
        return product.getErrorMessage() == null ? ResponseEntity.ok().body(product) : ResponseEntity.status(HttpStatus.CONFLICT).body(product);
    }


    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id, @RequestBody ProductAddRequest request) {
        var product = productService.update(id, request.getName());
        return product.getErrorMessage() == null ? ResponseEntity.ok().body(product) : ResponseEntity.status(HttpStatus.NO_CONTENT).body(product);

    }

    @PostMapping("/open")
    public ResponseEntity<ProductResponse> openProduct(@RequestBody ClientProductOpenRequest request) {
        try {
            clientProductService.openProduct(request.getProductId(), request.getClientId());
        } catch (ClientProductException | ProductNotFoundException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(ProductResponse.builder().errorMessage(e.getMessage()).build());
        }
        return ResponseEntity.ok().build();

    }
}

