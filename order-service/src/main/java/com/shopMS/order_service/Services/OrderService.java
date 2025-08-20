package com.shopMS.order_service.Services;

import com.shopMS.order_service.DTO.OrderDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OrderService {
    List<OrderDTO> getAllOrders();
    OrderDTO getOrderById(Long id);
    OrderDTO createOrder(OrderDTO OrderDTO);
    OrderDTO updateOrder(Long id, OrderDTO OrderDTO);
    void deleteOrder(Long id);
}
