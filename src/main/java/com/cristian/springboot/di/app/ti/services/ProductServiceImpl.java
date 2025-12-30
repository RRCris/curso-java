package com.cristian.springboot.di.app.ti.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.cristian.springboot.di.app.ti.models.Product;
import com.cristian.springboot.di.app.ti.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
    private ProductRepository repository;

    public ProductServiceImpl(@Qualifier("productJson") ProductRepository repository) {
        this.repository = repository;
    }

    @Autowired
    private Environment enviroment;

    public List<Product> findAll() {
        return repository.findAll().stream().map(item -> {
            var newItem = item.clone();
            Double newPrice = item.getPrice() * enviroment.getProperty("config.price.tax", Double.class);
            newItem.setPrice(newPrice.longValue());
            return newItem;
        }).collect(Collectors.toList());
    }

    public Product findByID(Long id) {
        return repository.findByID(id);
    }
}
