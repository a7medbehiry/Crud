package com.crud.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.crud.entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
    
}
