package com.sorokin.client_processing.services;


import com.sorokin.client_processing.DTO.ClientProductEvent;
import com.sorokin.client_processing.enums.ProductStatus;
import com.sorokin.client_processing.exceptions.ClientProductException;
import com.sorokin.client_processing.exceptions.ProductNotFoundException;
import com.sorokin.client_processing.kafka.producers.ClientProductProducer;
import com.sorokin.client_processing.models.ClientProduct;
import com.sorokin.client_processing.models.Product;
import com.sorokin.client_processing.repositories.ClientProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;


@Service
public class ClientProductService {

    private ClientProductProducer clientProductProducer;
    private ClientProductRepository clientProductRepository;
    private ProductService productService;

    @Autowired
    public ClientProductService(ClientProductProducer clientProductProducer, ClientProductRepository clientProductRepository, ProductService productService) {
        this.clientProductProducer = clientProductProducer;
        this.clientProductRepository = clientProductRepository;
        this.productService = productService;
    }

    @Transactional
    public void openProduct(Long productId, String clientId) {
        var product = productService.find(productId);

        if (product.getErrorMessage() != null) {
            throw new ProductNotFoundException(product.getErrorMessage());
        }

        if (clientProductRepository.existsByProductIdAndClientId(productId, clientId)) {
            throw new ClientProductException("Client already own this product");
        }

        clientProductRepository.save(buildClientProduct(productId, clientId));
        clientProductProducer.send(buildClientProductEvent(product.getProduct(), clientId));
    }

    private ClientProduct buildClientProduct(Long productId, String clientId) {
        return ClientProduct.builder()
                .productId(productId)
                .clientId(clientId)
                .status(ProductStatus.ACTIVE)
                .openDate(LocalDate.now())
                .build();
    }

    private ClientProductEvent buildClientProductEvent(Product product, String clientId) {
        return ClientProductEvent.builder()
                .clientId(clientId)
                .productId(product.getId())
                .productKey(product.getKey())
                .openDate(LocalDate.now())
                .build();
    }
}
