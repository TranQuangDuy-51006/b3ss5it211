package org.example.session05_exercise03.service;


import org.example.session05_exercise03.model.Product;

import java.util.List;
import java.util.Map;

public interface ProductService {
    //Exercise03
    List<Product> getAllProducts(); // Thay đổi ở đây
    Product getProductById(Long id);
    Product createProduct(Product product);
    //Exercise04
    Product updateProduct(Long id, Product productDetails);
    Product patchProduct(Long id, Map<String, Object> updates);
    void deleteProduct(Long id);
}