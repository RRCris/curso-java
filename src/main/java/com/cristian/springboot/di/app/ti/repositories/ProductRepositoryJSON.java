package com.cristian.springboot.di.app.ti.repositories;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import com.cristian.springboot.di.app.ti.models.Product;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ProductRepositoryJSON implements ProductRepository {

    private List<Product> list;

    public ProductRepositoryJSON() {
        Resource resource = new ClassPathResource("json/product.json");
        processResource(resource);

    }

    public ProductRepositoryJSON(Resource resource) {
        processResource(resource);
    }

    private void processResource(Resource resource) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            list = Arrays.asList(objectMapper.readValue(resource.getInputStream(), Product[].class));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ProductRepositoryJSON(List<Product> list) {
        this.list = list;
    }

    @Override
    public List<Product> findAll() {
        return list;
    }

    @Override
    public Product findByID(Long id) {
        return this.list.stream().filter(item -> item.getId().equals(id)).findFirst().orElseThrow();
    }

}
