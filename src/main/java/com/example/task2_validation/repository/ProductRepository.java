package com.example.task2validation.repository;

import com.example.task2validation.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Bu arayüzün bir Spring bileşeni olduğunu belirtir
public interface ProductRepository extends JpaRepository<Product, Long> {
}