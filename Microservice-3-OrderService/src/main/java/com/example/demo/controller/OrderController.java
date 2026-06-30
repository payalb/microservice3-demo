package com.example.demo.controller;

import org.apache.logging.log4j.core.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo	.dto.Order;
import com.example.demo.dto.OrderResponse;
import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	@Autowired OrderService orderService;
	
	Logger logger = Logger.getLogger(OrderController.class);
	
	// Example endpoint method
	@PostMapping
	 public ResponseEntity<OrderResponse> createOrder(@RequestBody Order order) {
		Order newOrder= orderService.createOrder(order);
	     return ResponseEntity.ok(new OrderResponse(newOrder.getId()));
	 }
	
	// Example endpoint method
	 @GetMapping("/{id}")
	 public ResponseEntity<Order> getOrder(@PathVariable long id) {
	     return ResponseEntity.ok(orderService.getOrderById(id));
	             
	 }
	
	 @GetMapping
	 public ResponseEntity<Order> getOrdersForUser(@RequestParam long userid) {
	     return ResponseEntity.ok(orderService.getOrderByUserId(userid));
	             
	 }
	// Add more methods as needed for your application
}


