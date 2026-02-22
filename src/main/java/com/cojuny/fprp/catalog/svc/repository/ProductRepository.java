package com.cojuny.fprp.catalog.svc.repository;

import com.cojuny.fprp.catalog.svc.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {

    List<Product> findByActiveTrue();

    List<Product> findByCategoryAndActiveTrue(String category);
}