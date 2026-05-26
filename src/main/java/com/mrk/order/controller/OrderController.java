package com.mrk.order.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mrk.order.dto.OrderDTO;
import com.mrk.order.dto.OrderDTOFromFrantEnd;
import com.mrk.order.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/orderapi")
@Tag(name = "OrderMicroservice APIs", description = "OrderMicroservice Microservice APIs")
public class OrderController {
	
	private static final Logger logger = LoggerFactory.getLogger(OrderController.class);
	
	@Autowired
	private OrderService orderService;
	
	@PostMapping("/saveorder")
	@Operation(summary = "Save all order")
	public ResponseEntity<OrderDTO> orderSave(@RequestBody OrderDTOFromFrantEnd orderFromFE){
		logger.info("We are in ResponseEntity {}");
		 OrderDTO save =orderService.saveOrderInDB(orderFromFE);
		 logger.info("Order saved successfully");
		return new ResponseEntity<OrderDTO>(save,HttpStatus.CREATED);
	}
	

}
