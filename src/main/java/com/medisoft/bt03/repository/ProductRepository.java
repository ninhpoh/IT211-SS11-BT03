package com.medisoft.bt03.repository;

import com.medisoft.bt03.entity.Product;

import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String productId);
}