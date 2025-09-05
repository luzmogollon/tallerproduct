package com.taller.product.repository.dao;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "products")
public class ProductDao {

    @Id
    private Integer id;

    private String name;

    private Float price;

    private Integer stock;

}