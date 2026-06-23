package org.example.sklepinternetowy.mapper;

import org.example.sklepinternetowy.dto.OrderDto;
import org.example.sklepinternetowy.Cart;
import org.example.sklepinternetowy.CartItem;
import org.example.sklepinternetowy.model.order.Order;
import org.example.sklepinternetowy.model.order.OrderItem;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderMapper {

    // obiekt Order
    public static Order mapToOrder(OrderDto orderDto) {
        return Order.builder()
                .firstName(orderDto.getFirstName())
                .lastName(orderDto.getLastName())
                .address(orderDto.getAddress())
                .postCode(orderDto.getPostCode())
                .city(orderDto.getCity())
                .created(LocalDateTime.now()) // aktualny czas
                .build();
    }

    // przygotowanie listy OrderItemów
    public static List<OrderItem> mapToOrderItemList(Cart cart, Order order) {
        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem ci : cart.getCartItems()) {
            orderItems.add(new OrderItem(order.getOrderId(), ci.getItem().getId(), ci.getCounter()));
        }
        return orderItems;
    }
}