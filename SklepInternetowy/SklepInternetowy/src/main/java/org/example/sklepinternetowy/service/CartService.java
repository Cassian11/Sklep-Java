package org.example.sklepinternetowy.service;

import org.example.sklepinternetowy.Cart;
import org.example.sklepinternetowy.model.Item;
import org.example.sklepinternetowy.ItemOperation;
import org.example.sklepinternetowy.repository.ItemRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartService {
    private final Cart cart;
    private final ItemRepository itemRepository;

    @Autowired
    public CartService(Cart cart, ItemRepository itemRepository) {
        this.cart = cart;
        this.itemRepository = itemRepository;
    }

    public void itemOperation(Long itemId, ItemOperation operation) {
        Optional<Item> item = itemRepository.findById(itemId);

        item.ifPresent(i -> {
            switch (operation) {
                case INCREASE -> cart.addItem(i);
                case DECREASE -> cart.removeItem(i);
                case REMOVE -> cart.removeAllUnits(i);
            }
        });
    }
}