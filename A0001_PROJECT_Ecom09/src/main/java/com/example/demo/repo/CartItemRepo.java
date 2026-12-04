package com.example.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Cart;
import com.example.demo.model.CartItem;
import com.example.demo.model.Product;

public interface CartItemRepo extends JpaRepository<CartItem, Long>{

	Optional<CartItem> findByCartAndProduct(Cart cart, Product product);
}
