package com.taller.product.service;

import com.taller.product.model.Product;
import com.taller.product.model.ProductUpdate;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    List<Product> findAll();

    Optional<Product> findById(Integer id);

    Product save(Product product);

    Product update(Integer id, ProductUpdate productUpdate);

    void deleteById(Integer id);

    Optional<Product> removeFromStock(Integer id, int quantity);

    Optional<Product> addToStock(Integer id, int quantity);
}
