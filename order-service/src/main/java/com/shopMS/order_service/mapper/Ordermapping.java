package com.shopMS.order_service.mapper;

import com.shopMS.order_service.DTO.OrderDTO;
import com.shopMS.order_service.Entities.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface Ordermapping {
    OrderDTO toOrderDto(Order order);

    Order fromOrderDto(OrderDTO categorieDTO);
}
