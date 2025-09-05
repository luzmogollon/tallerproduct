package com.taller.product.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.taller.product.model.Product;
import com.taller.product.model.ProductUpdate;
import com.taller.product.repository.ProductRepository;
import com.taller.product.repository.dao.ProductDao;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    // Mapper: ProductDao -> Product
    private Product toProduct(ProductDao dao) {
        return new Product(
            dao.getId() != null ? Integer.valueOf(dao.getId()) : null,
            dao.getName(),
            dao.getPrice(),
            dao.getStock()
        );
    }

    // Mapper: Product -> ProductDao
    private ProductDao toProductDao(Product product) {
        ProductDao dao = new ProductDao();
        dao.setId(product.getId() != null ? product.getId() : null);
        dao.setName(product.getName());
        dao.setPrice(product.getPrice());
        dao.setStock(product.getStock());
        return dao;
    }

    @Override
    public void deleteById(Integer id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll()
                .stream()
                .map(this::toProduct)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Product> findById(Integer id) {
        return productRepository.findById(id)
                .map(this::toProduct);
    }

    @Override
    public Product save(Product product) {
        UUID uuid = UUID.randomUUID();
        int id = (int) (uuid.getMostSignificantBits() & 0x7FFFFFFF);
        product.setId(id);
        ProductDao saved = productRepository.save(toProductDao(product));
        return toProduct(saved);
    }

    @Override
    public Product update(Integer id, ProductUpdate productUpdate) {
        ProductDao dao = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        dao.setName(productUpdate.getName());
        dao.setPrice(productUpdate.getPrice());
        ProductDao updated = productRepository.save(dao);
        return toProduct(updated);
    }

    @Override
    public Optional<Product> removeFromStock(Integer id, int quantity) {
        return productRepository.findById(id)
            .map(dao -> {
                int newStock = dao.getStock() - quantity;
                if (newStock < 0) {
                    throw new RuntimeException("No hay stock disponible para el producto");
                }
                dao.setStock(newStock);
                ProductDao updated = productRepository.save(dao);
                return toProduct(updated);
            });
    }

    @Override
    public Optional<Product> addToStock(Integer id, int quantity) {
        return productRepository.findById(id)
            .map(dao -> {
                dao.setStock(dao.getStock() + quantity);
                ProductDao updated = productRepository.save(dao);
                return toProduct(updated);
            });
    }
}
