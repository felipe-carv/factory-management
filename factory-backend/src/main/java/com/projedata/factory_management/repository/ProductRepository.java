package com.projedata.factory_management.repository;

import com.projedata.factory_management.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}