package com.sorokin.client_processing.repositories;

import com.sorokin.client_processing.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByName(String name);

    Optional<Product> findById(Long id);

    void deleteById(Long id);

    boolean existsById(Long id);
}
