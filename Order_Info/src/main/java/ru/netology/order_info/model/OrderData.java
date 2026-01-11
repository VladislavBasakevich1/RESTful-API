package ru.netology.order_info.model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
public class OrderData implements CommandLineRunner {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void run(String[] args) {
        List<Order> orders = new ArrayList<>();
        orders.add(Order.builder()
                .userId(1L)
                .orderAmount("1300")
                .orderCurrency("RUB")
                .items(Collections.singletonList("Молоко"))
                .build());
        orders.add(Order.builder()
                .userId(2L)
                .orderAmount("1000")
                .orderCurrency("RUB")
                .items(Collections.singletonList("Хлеб"))
                .build());
        orders.add(Order.builder()
                .userId(3L)
                .orderAmount("800")
                .orderCurrency("RUB")
                .items(Collections.singletonList("Конфеты"))
                .build());

        orders.forEach(order -> entityManager.persist(order));
    }
}
