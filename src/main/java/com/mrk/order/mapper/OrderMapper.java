package com.mrk.order.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.mrk.order.dto.OrderDTO;
import com.mrk.order.entity.Order;

@Mapper
public interface OrderMapper {
	
      OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);
      Order  mapOrderDTOToOder(OrderDTO orderDTO);
      OrderDTO  mapOrderToOrderDTo(Order order);
}
