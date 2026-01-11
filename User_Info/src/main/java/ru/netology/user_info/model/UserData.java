package ru.netology.user_info.model;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserData implements CommandLineRunner {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void run(String[] arg) {
        List<User> users = new ArrayList<>();
        users.add(User.builder()
                .fullName("Иванов И.Щ.")
                .deliveryAddress("Москва")
                .phoneNumber("123456")
                .email("s@dfgr.com")
                .build());
        users.add(User.builder()
                .fullName("Петров Щ.И.")
                .deliveryAddress("Самара")
                .phoneNumber("234567")
                .email("e@rtyfhrh.com")
                .build());
        users.add(User.builder()
                .fullName("Сидоров А.Н.")
                .deliveryAddress("Калуга")
                .phoneNumber("987654")
                .email("k@gfgjhfs.com")
                .build());
        users.forEach(user -> entityManager.persist(user));
    }
}
