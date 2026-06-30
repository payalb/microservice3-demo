package com.example.demo.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.CartRepository;
import com.example.demo.dto.Cart;
import com.example.demo.dto.OrderResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class CartServiceImpl implements CartService {
	
	private static final ObjectMapper mapper = new ObjectMapper();

	@Autowired CartRepository cartRepository;
	
	@Autowired OrderClient orderClient; 
	
	Logger logger = LogManager.getLogger(CartServiceImpl.class);
	
	@Override
	public OrderResponse saveCart(Cart cart) {
		logger.info("CartServiceImpl: Saving cart for userId: {} " , cart.getUserId());
		Cart userCart = cartRepository.findByUserId(cart.getUserId());
		if(null != userCart) {
			userCart.getProducts().putAll(cart.getProducts());
			userCart.setTotalPrice(cart.getTotalPrice()+ userCart.getTotalPrice());
			cart= userCart;
		}
		Cart cartSaved=  cartRepository.save(cart);
		// Modify it later to return the created cart with a 201 status code and the location of the created resource in the response header		
		logger.debug("CartServiceImpl: Making api call to OrderService to create order for userId: {}" , cart.getUserId());
		OrderResponse response= orderClient.createOrder(cartSaved.getOrderRequest());
		try {
			if(response == null) {
				logger.error("CartServiceImpl: Received null response from OrderService");
			} else
			logger.debug("CartServiceImpl: Received response from OrderService with orderId: {} " , mapper.writeValueAsString(response));
		} catch (JsonProcessingException e) {
			logger.error("CartServiceImpl: Error while converting OrderResponse to JSON string: {}", e);
		}
		logger.info("CartServiceImpl: Cart saved successfully for userId: {}  with orderId: {} " , cart.getUserId() , response.getOrderId());
		return response;
	}
	
	@Override
	public Cart getCartByUserId(int userId) {
		return cartRepository.findByUserId(userId);
	}

	

}
