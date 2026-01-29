package com.amazon.order.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.order.api.entity.OrderEntity;
import com.amazon.order.api.request.OrderRequest;
import com.amazon.order.api.service.OrderService;

@RestController
@RequestMapping("/amazon")
public class OrderController {
	@Autowired
	OrderService orderService;
	
	@PostMapping("/placeOrder")
	public String placeOrder(@RequestBody  OrderRequest orderRequest) {
		
		System.out.println("OrderController.placeOrder()");
		String respons =orderService.createOrder(orderRequest);
		
		return respons;
	}
	//get All
	@GetMapping("/orders")
	public List<OrderEntity> getAllOrders(){
		
		return orderService.getAllOrders();
	}
	//get by id
	@GetMapping("/orders/{id}")
	public OrderEntity getOrder(@PathVariable int id) {
	
		return orderService.getOrderById(id);
	}
	//delete
	@DeleteMapping("/orders/{id}")
	public String deleteById(@PathVariable int id) {
		
		return orderService.deleteOrderById(id);
	}
	//update
	@PutMapping("/orders/{id}")
	public String updateOrder(@PathVariable int id , @RequestBody OrderRequest orderRequest) {
		
		return orderService.updateOrder(id, orderRequest);
		
	}
	

}
