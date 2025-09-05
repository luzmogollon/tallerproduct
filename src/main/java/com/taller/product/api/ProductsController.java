package com.taller.product.api;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.taller.product.model.Product;
import com.taller.product.model.ProductCreate;
import com.taller.product.model.ProductUpdate;
import com.taller.product.model.ProductsIdPurchasePostRequest;
import com.taller.product.model.ProductsIdStockPatchRequest;
import com.taller.product.service.ProductService;

import jakarta.validation.Valid;

@RestController
public class ProductsController implements ProductsApi {

    private final ProductService productService;

    public ProductsController(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public ResponseEntity<List<Product>> productsGet() {
        List<Product> products = productService.findAll();
        return ResponseEntity.ok(products);
    }

    @Override
    public ResponseEntity<Void> productsIdDelete(Integer id) {
        productService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Product> productsIdGet(Integer id) {
        return productService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Product> productsIdPut(Integer id, @Valid ProductUpdate productUpdate) {
        Product updatedProduct = productService.update(id, productUpdate);
        return ResponseEntity.ok(updatedProduct);
    }

    @Override
    public ResponseEntity<Product> productsPost(@Valid ProductCreate productCreate) {
        Product product = new Product(null, productCreate.getName(), productCreate.getPrice(), productCreate.getStock());
        Product savedProduct = productService.save(product);
        return ResponseEntity.status(201).body(savedProduct);
    }

    @Override 
    public ResponseEntity<Product> productsIdPurchasePost(Integer id,
            @Valid ProductsIdPurchasePostRequest productsIdPurchasePostRequest) {
        return productService.removeFromStock(id, productsIdPurchasePostRequest.getQuantity())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Product> productsIdStockPatch(Integer id,
            @Valid ProductsIdStockPatchRequest productsIdStockPatchRequest) {
        return productService.addToStock(id, productsIdStockPatchRequest.getQuantity())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
