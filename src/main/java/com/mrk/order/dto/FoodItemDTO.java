package com.mrk.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodItemDTO {             // it  is coming from foodcatalogue microservice 

	private Integer id;
	private String itemName;
	private String itemDescription;
	private boolean isVeg;
	private Number price;
	private Integer restaurantId;
//	@Column(nullable = false, columnDefinition = "INT DEFAULT 0")
	private Integer quality;
}
