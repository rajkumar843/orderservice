package com.mrk.order.entity;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import com.mrk.order.dto.FoodItemDTO;
import com.mrk.order.dto.Restaurant;
import com.mrk.order.dto.UserDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("order")       // in mongodb we have every thing documented like Jsone
public class Order {
  private Integer orderId;
  private List<FoodItemDTO> foodItemList;
  private Restaurant restaurant;
  private UserDTO userDTO;
	

}
