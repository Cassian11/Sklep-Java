package org.example.sklepinternetowy.service;

import org.example.sklepinternetowy.dto.OrderDto;
import org.example.sklepinternetowy.mapper.OrderMapper;
import org.example.sklepinternetowy.Cart;
import org.example.sklepinternetowy.model.order.Order;
import org.example.sklepinternetowy.repository.order.OrderItemRepository;
import org.example.sklepinternetowy.repository.order.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final Cart cart;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    @Autowired
    public OrderService(Cart cart, OrderRepository orderRepository, OrderItemRepository orderItemRepository) {
        this.cart = cart;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    public void saveOrder(OrderDto orderDto) {
        Order order = OrderMapper.mapToOrder(orderDto);
        orderRepository.save(order);
        orderItemRepository.saveAll(OrderMapper.mapToOrderItemList(cart, order));

        // Wyczyszczenie koszyka po zapisie
        cart.clearCart();
    }
}