package org.example.sklepinternetowy;

import org.example.sklepinternetowy.model.Item;
import org.example.sklepinternetowy.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DbInit implements CommandLineRunner {
    private final ItemRepository itemRepository;

    @Autowired
    public DbInit(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        itemRepository.saveAll(List.of(
                new Item("Karta graficzna MSI GeForce RTX 5060 8G VENTUS 2X OC", new BigDecimal("1289.0"),
                "https://images.morele.net/i1064/15233914_0_i1064.jpg"),
                new Item("GIGABYTE Karta graficzna Radeon RX 9070 XT GAMING OC 16GB GD", new BigDecimal("2929.0"),
                "https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcSyLStOTe4OjcxJkxoQi3MbqaE4KlAMBmxkD-2fezUUyvrB33E1vwhuVEFzjYOnj2YDZHe4P37lMLpQuE4yQA143KDt6ADArrx9xpzV-nTKtRoNKSfCkwwrp6j4&usqp=CAc"),
                new Item("Karta graficzna ASUS DUAL GeForce RTX 5070 OC 12GB GDDR7", new BigDecimal("2524.5"),
                        "https://encrypted-tbn3.gstatic.com/shopping?q=tbn:ANd9GcSiaSlFfa1D78sKHJLPllJMpt16FRfI--Nsz1GAYAz5IaU5rbFC_9UAb6XTucvFAKWrr8jEcTlM9zCad2TuSPdZiyjuuZErDzqB0Ed5vEm_2Atq6sUjLm9rSdxbU06Wx_OuCbWVnvKDxaU&usqp=CAc")
        ));
    }
}
