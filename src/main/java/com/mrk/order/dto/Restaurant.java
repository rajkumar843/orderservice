package com.mrk.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Restaurant {                        // its a rsservice dto or entity
	private Integer id;
	private String name;
	private String address;
	private String city;
	private String restaurantDescription;

}
