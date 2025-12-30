package com.cristian.springboot.di.app.ti.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.cristian.springboot.di.app.ti.models.Product;
import com.cristian.springboot.di.app.ti.services.ProductService;

@RestController

public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("product/list")
    public List<Product> getListProducts() {

        return service.findAll();
    }

    @GetMapping("product/{id}")
    public Product getProductByID(@PathVariable Long id) {

        return service.findByID(id);
    }
}
