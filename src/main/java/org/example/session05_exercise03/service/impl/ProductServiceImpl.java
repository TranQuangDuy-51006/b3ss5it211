package org.example.session05_exercise03.service.impl;


import org.example.session05_exercise03.model.Product;
import org.example.session05_exercise03.repository.ProductRepository;
import org.example.session05_exercise03.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    //Exercise03
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll(); // Lấy hết tất cả sản phẩm
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @Override
    public Product createProduct(Product product) {
        product.setId(null);
        return productRepository.save(product);
    }

    //Exercise04
    @Override
    public Product updateProduct(Long id, Product productDetails) {
        Product existingProduct = getProductById(id);
        if (existingProduct == null) return null;

        existingProduct.setName(productDetails.getName());
        existingProduct.setPrice(productDetails.getPrice());
        return productRepository.save(existingProduct);
    }

    @Override
    public Product patchProduct(Long id, Map<String, Object> updates) {
        Product existingProduct = getProductById(id);
        if (existingProduct == null) return null;

        if (updates.containsKey("name")) {
            existingProduct.setName((String) updates.get("name"));
        }
        if (updates.containsKey("price")) {
            existingProduct.setPrice(Double.parseDouble(updates.get("price").toString()));
        }
        return productRepository.save(existingProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        Product existingProduct = getProductById(id);
        if (existingProduct != null) {
            productRepository.delete(existingProduct);
        }
    }
}
