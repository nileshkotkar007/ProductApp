package com.productApp.service;

import com.productApp.model.Item;
import com.productApp.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    List<Product> getAllProducts();

    Optional<Product> getProductById(Integer id);

    Product createProduct(Product product);

    Product updateProduct(Integer id, Product product);

    void deleteProduct(Integer id);

    List<Item> getItemsByProductId(Integer productId);
}
