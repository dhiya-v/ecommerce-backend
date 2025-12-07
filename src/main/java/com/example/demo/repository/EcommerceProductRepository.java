package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.EcommerceProduct;

public interface EcommerceProductRepository extends JpaRepository<EcommerceProduct,Long> {

	List<EcommerceProduct> findByNameContaining(String name);
}
