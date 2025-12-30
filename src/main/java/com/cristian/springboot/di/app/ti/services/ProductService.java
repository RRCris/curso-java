package com.cristian.springboot.di.app.ti.services;

import java.util.List;

import com.cristian.springboot.di.app.ti.models.Product;

public interface ProductService {
    public List<Product> findAll();

    public Product findByID(Long id);
}
