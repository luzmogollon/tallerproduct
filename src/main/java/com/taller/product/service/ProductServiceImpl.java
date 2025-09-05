package com.taller.product.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.taller.product.model.Product;
import com.taller.product.model.ProductUpdate;

@Service
public class ProductServiceImpl implements ProductService {

    private final Map<Integer, Product> products = new HashMap<>();

    {
        products.put(1, new Product(1, "Producto A", 10.0f, 10));
        products.put(2, new Product(2, "Producto B", 20.0f, 20));
        products.put(3, new Product(3, "Producto C", 30.0f, 100));
    }


    @Override
    public void deleteById(Integer id) {
        products.remove(id);
    }

    @Override
    public List<Product> findAll() {
        return List.copyOf(products.values());
    }

    @Override
    public Optional<Product> findById(Integer id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public Product save(Product product) {
        int newId = products.keySet().stream().max(Integer::compareTo).orElse(0) + 1;
        product = new Product(newId, product.getName(), product.getPrice(), product.getStock());
        products.put(newId, product);
        return product;
    }

    @Override
    public Product update(Integer id, ProductUpdate productUpdate) {
        
        Integer stock = findById(id)
            .map(Product::getStock)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        Product product = new Product(id, productUpdate.getName(), productUpdate.getPrice(), stock);
        products.put(id, product);
        return product;
    }

    @Override
    public Optional<Product> removeFromStock(Integer id, int quantity) {
        Product product = products.get(id);
        if (product == null) {
            return Optional.empty();
        }
        int newStock = product.getStock() - quantity;
        if (newStock < 0) {
            throw new RuntimeException("No hay stock disponible para el producto");
        }
        Product updatedProduct = new Product(
            product.getId(),
            product.getName(),
            product.getPrice(),
            newStock
        );
        products.put(id, updatedProduct);
        return Optional.of(updatedProduct);
    }

    @Override
    public Optional<Product> addToStock(Integer id, int quantity) {
        Product product = products.get(id);
        if (product == null) {
            return Optional.empty();
        }
        int newStock = product.getStock() + quantity;
        Product updatedProduct = new Product(
            product.getId(),
            product.getName(),
            product.getPrice(),
            newStock
        );
        products.put(id, updatedProduct);
        return Optional.of(updatedProduct);
    }

}
