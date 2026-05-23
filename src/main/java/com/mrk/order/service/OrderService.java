package com.mrk.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mrk.order.dto.OrderDTO;
import com.mrk.order.dto.OrderDTOFromFrantEnd;
import com.mrk.order.dto.UserDTO;
import com.mrk.order.entity.Order;
import com.mrk.order.mapper.OrderMapper;
import com.mrk.order.repo.OrderRepo;

@Service
public class OrderService {
	
	@Autowired
	private OrderRepo orderRepo;
	
	@Autowired
	private SequenceGenerator sequenceGn;
	
	@Autowired
	private RestTemplate restTemplate;
	
	public OrderDTO saveOrderInDB(OrderDTOFromFrantEnd orderDetails) {
		   Integer newOrderId =sequenceGn.generateNextOrderId();
		   UserDTO userDTO =fetchUserDetailsFromUserId(orderDetails.getUserId());
		   Order orderToBeSaved = new Order(newOrderId, orderDetails.getFoodItemList(), orderDetails.getRestaurant(), userDTO);
		   orderRepo.save(orderToBeSaved);
		  return OrderMapper.INSTANCE.mapOrderToOrderDTo(orderToBeSaved);
	}
	
	public UserDTO fetchUserDetailsFromUserId(Integer userId) {
		 return restTemplate.getForObject("http://userinfo/usersapi/fetchById/"+userId, UserDTO.class);
	
	}

}
