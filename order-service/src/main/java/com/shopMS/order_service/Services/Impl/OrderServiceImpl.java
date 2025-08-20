package com.shopMS.order_service.Services.Impl;

import com.shopMS.order_service.DTO.OrderDTO;
import com.shopMS.order_service.DTO.Product;
import com.shopMS.order_service.Entities.Order;
import com.shopMS.order_service.Repository.OrderRepository;
import com.shopMS.order_service.Services.OrderService;
import com.shopMS.order_service.clientFeign.ProductClient;
import com.shopMS.order_service.mapper.Ordermapping;
import jakarta.persistence.EntityNotFoundException;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private Ordermapping ordermapping;
    ProductClient productClient;
    public OrderServiceImpl(OrderRepository orderRepository, ProductClient productClient,Ordermapping ordermapping) {
        this.orderRepository = orderRepository;
        this.ordermapping = ordermapping;
        this.productClient=  productClient;
    }



    public Product getProduct(Long productId) {
        return productClient.getProductById(productId);
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(order -> {
                    OrderDTO orderDTO = ordermapping.toOrderDto(order);

                    // Récupérer les détails de chaque produit
                    List<Product> detailedProducts = orderDTO.getProductIds()
                            .stream()
                            .map(this::getProduct) // appelle ProductClient
                            .collect(Collectors.toList());

                    orderDTO.setProducts(detailedProducts);
                    return orderDTO;
                })
                .collect(Collectors.toList());
    }


    @Override
    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Commande non trouvée avec id " + id));
        OrderDTO orderDTO = ordermapping.toOrderDto(order);
        List<Product> listProduit_order = orderDTO.getProductIds()
                .stream()
                .map(this::getProduct)
                .collect(Collectors.toList());
        orderDTO.setProducts(listProduit_order);
        return orderDTO ;
    }

    @Override
    public OrderDTO createOrder(OrderDTO orderDTO) {
        orderDTO.setDateCommande(LocalDateTime.now());
        Order order = ordermapping.fromOrderDto(orderDTO);
        Order savedOrder = orderRepository.save(order);
        return ordermapping.toOrderDto(savedOrder);
    }

    @Override
    public OrderDTO updateOrder(Long id, OrderDTO orderDTO) {
        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Commande non trouvée avec id " + id));


        existingOrder.setProductIds(orderDTO.getProductIds());
        existingOrder.setMontant(orderDTO.getMontant());
        existingOrder.setUtilisateurId(orderDTO.getUtilisateurId());
        existingOrder.setDateCommande(orderDTO.getDateCommande() != null ? orderDTO.getDateCommande() : existingOrder.getDateCommande());

        Order updatedOrder = orderRepository.save(existingOrder);
        return ordermapping.toOrderDto(updatedOrder);
    }

    @Override
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new EntityNotFoundException("Commande non trouvée avec id " + id);
        }
        orderRepository.deleteById(id);
    }
}
