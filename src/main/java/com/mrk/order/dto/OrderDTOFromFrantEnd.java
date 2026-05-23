package com.mrk.order.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTOFromFrantEnd {
	private List<FoodItemDTO> foodItemList;
	private Integer userId;
	private Restaurant restaurant;

}
