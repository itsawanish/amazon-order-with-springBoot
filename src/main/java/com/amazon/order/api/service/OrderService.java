package com.amazon.order.api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amazon.order.api.entity.OrderEntity;
import com.amazon.order.api.repository.OrderRepository;
import com.amazon.order.api.request.OrderRequest;

@Service
public class OrderService {
	@Autowired
	OrderRepository orderRepository;

	public String createOrder(OrderRequest orderRequest) {

		OrderEntity entity = new OrderEntity();
		
		entity.setItemName(orderRequest.getItemName());
		entity.setPrice(orderRequest.getPrice());
		entity.setDescription(orderRequest.getDescription());
		
		entity = orderRepository.save(entity);

		int orderId = entity.getId();
		
		if (orderId > 0) {
			return "order has been placed ,,Order id is  " + orderId;
		}

		return "unable to place Order:";
	}

	// findAll
	public List<OrderEntity> getAllOrders() {
		
		return (List<OrderEntity>) orderRepository.findAll();
	}
	// findById

	public OrderEntity getOrderById(int id) {
		
		return orderRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("order not found by id-> " + id));
	}

	// Delete order by Id
	public String deleteOrderById(int id) {
		
		if (!orderRepository.existsById(id)) {
			return "Order not found by this Id"+id;
		}
		orderRepository.deleteById(id);
		
		return "Your Order was deleted Successfully: " + id;
	}
	//update
	public String updateOrder(int id,OrderRequest orderRequest) {
		
		OrderEntity entity= orderRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("order not found by Id "+id));
		
		entity.setItemName(orderRequest.getItemName());
		entity.setPrice(orderRequest.getPrice());
		entity.setDescription(orderRequest.getDescription());
		
		orderRepository.save(entity);
		
		return "Order successFully Upadte by Id "+id;
	}

}
