package com.example.demo.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Cart;
import com.example.demo.dto.OrderResponse;
import com.example.demo.service.CartService;

@RestController
@RequestMapping("/users/{userId}/cart")
public class CartController {
	
	@Autowired CartService cartService;
	
	Logger logger = LogManager.getLogger(CartController.class);
	
	@PostMapping
	public ResponseEntity<OrderResponse> saveCart(@RequestBody Cart cart) {
		logger.info("Received request to save cart for userId: " + cart.getUserId());
		OrderResponse orderId=  cartService.saveCart(cart);
		//Modify it later to return the created user with a 201 status code
		//and the location of the created resource in the response header
		logger.info("Cart saved successfully for userId: " + cart.getUserId() + " with orderId: " + orderId);
		return new ResponseEntity<>(orderId, HttpStatus.CREATED);
	}
	// Add more endpoints as needed for user management, e.g., getUserById, updateUser, deleteUser, etc.
	@GetMapping
	public ResponseEntity<Cart> getCartByUserId(@PathVariable int userId) {
		logger.info("CartController: Received request to get cart for userId: " + userId);
		Cart cart = cartService.getCartByUserId(userId);
		if (cart != null) {
			logger.info("CartController: Cart found for userId: " + userId);
			return new ResponseEntity<>(cart, HttpStatus.OK);
		} else {
			logger.warn("CartController: No cart found for userId: " + userId);
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
}
