package com.example.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lms.entity.Cart;

public interface CartRepository extends JpaRepository<Cart,Long> {
    
}
