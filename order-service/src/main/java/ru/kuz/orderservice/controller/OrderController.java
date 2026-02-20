package ru.kuz.orderservice.controller;

import org.springframework.web.bind.annotation.*;
import ru.kuz.common.dto.OrderDto;


import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @GetMapping("/{id}")
    public OrderDto getOrder(@PathVariable Long id) {
        // Имитация ответа от сервиса заказов
        return new OrderDto(
                id,
                3L,                    // userId = 3 (как в вашем примере)
                "Тестовый продукт",
                2,
                1500,
                "CREATED"
        );
    }

    @GetMapping("/user/{userId}")
    public List<OrderDto> getOrdersByUser(@PathVariable Long userId) {
        return Arrays.asList(
                new OrderDto(1L, userId, "Продукт 1", 1, 500, "DELIVERED"),
                new OrderDto(2L, userId, "Продукт 2", 3, 3000, "CREATED")
        );
    }

}