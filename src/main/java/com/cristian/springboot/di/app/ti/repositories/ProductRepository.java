package com.cristian.springboot.di.app.ti.repositories;

import java.util.List;

import com.cristian.springboot.di.app.ti.models.Product;

public interface ProductRepository {
    List<Product> findAll();

    Product findByID(Long id);
}
