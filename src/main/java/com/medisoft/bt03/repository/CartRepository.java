package com.medisoft.bt03.repository;

import com.medisoft.bt03.entity.ShoppingCart;

import java.util.Optional;

public interface CartRepository {

    Optional<ShoppingCart> findByUserId(String userId);

    ShoppingCart save(ShoppingCart cart);
}