package com.cristian.springboot.di.app.ti;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.Resource;

import com.cristian.springboot.di.app.ti.repositories.ProductRepository;
import com.cristian.springboot.di.app.ti.repositories.ProductRepositoryJSON;

@SpringBootApplication
public class TiApplication {

	@Value("classpath:json/product.json")
	private Resource resource;

	@Bean("productJson")
	ProductRepository productRepositoryJSON() {
		return new ProductRepositoryJSON(resource);
	}

	public static void main(String[] args) {
		SpringApplication.run(TiApplication.class, args);
	}

}
