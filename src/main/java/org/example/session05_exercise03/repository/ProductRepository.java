package org.example.session05_exercise03.repository;

import org.example.session05_exercise03.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
