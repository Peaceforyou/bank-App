package com.sorokin.client_processing.services;

import com.sorokin.client_processing.enums.ProductKey;
import com.sorokin.client_processing.exceptions.ProductAlreadyExistException;
import com.sorokin.client_processing.exceptions.ProductNotFoundException;
import com.sorokin.client_processing.models.Product;
import com.sorokin.client_processing.repositories.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Date;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private Product product;

    String newName;
    @BeforeEach
    void init() {
        product = Product.builder()
                .name("Silver debit card")
                .key(ProductKey.DC)
                .productId("5564856L")
                .createDate(Date.valueOf("1990-05-15")).productId("774737")
                .build();
        newName = "newName";
    }

    @DisplayName("Should throw exception when id already exists")
    @Test
    void shouldThrowExceptionWithProductExist() {

        when(repository.existsByName(product.getName())).thenReturn(true);

        assertThrows(ProductAlreadyExistException.class,
                () -> service.save(product));
        verify(repository,never()).save(any(Product.class));
    }


    @DisplayName("Should save product")
    @Test
    void shouldSaveProduct() {

        when(repository.existsByName(product.getName())).thenReturn(false);
        when(repository.save(any(Product.class))).thenReturn(product);

        Product resultProduct = service.save(product);

        assertAll(
                () -> assertNotNull(resultProduct),
                () -> assertEquals(product.getName(),resultProduct.getName()),
                () -> assertEquals(product.getKey(),resultProduct.getKey()),
                () -> assertEquals(product.getProductId(),resultProduct.getProductId()),
                () -> assertEquals(product.getCreateDate(),resultProduct.getCreateDate()),
                () -> verify(repository).save(any(Product.class))
                );
    }


    @DisplayName("Should throw exception when name does nt exist")
    @Test
    void shouldThrowExceptionWithProductNameNotFound() {
        when(repository.findById(product.getId())).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class,
                        () -> service.update(product.getId(),newName));
        verify(repository,never()).save(any(Product.class));
    }

    @DisplayName("Should change product name by id")
    @Test
    void shouldChangeProductName() {


        product.setName(newName);
        when(repository.findById(product.getId())).thenReturn(Optional.ofNullable(product));
        when(repository.save(any(Product.class))).thenReturn(product);

        assertEquals(product.getName(),
                        service.update(product.getId(),newName).getName());
        verify(repository).save(any(Product.class));
    }



    @DisplayName("Should remove product when id exists")
    @Test
    void shouldRemoveProductWhenIdExists() {
        when(repository.existsById(product.getId())).thenReturn(true);

        service.remove(product.getId());


        verify(repository).deleteById(product.getId());
        verify(repository, times(1)).deleteById(product.getId());
    }

    @DisplayName("should throw exception when id does not exist")
    @Test
    void shouldThrowExceptionWhenIdDoesNotExist() {
        when(repository.existsById(product.getId())).thenReturn(false);

        ProductNotFoundException exception = assertThrows(
                ProductNotFoundException.class,
                () -> service.remove(product.getId())
        );

        assertEquals("Product not found with id: " + product.getId(), exception.getMessage());
        verify(repository, never()).deleteById(any());
    }
}