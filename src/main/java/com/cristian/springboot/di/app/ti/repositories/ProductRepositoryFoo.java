package com.cristian.springboot.di.app.ti.repositories;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.cristian.springboot.di.app.ti.models.Product;

@Repository("productFoo")
public class ProductRepositoryFoo implements ProductRepository {

    @Override
    public List<Product> findAll() {
        return Arrays.asList(new Product(1L, "Monitor Asus 27", 600L));
    }

    @Override
    public Product findByID(Long id) {
        return new Product(1L, "Monitor Asus 27", 600L);
    }

}
