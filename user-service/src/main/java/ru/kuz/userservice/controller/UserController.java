package ru.kuz.userservice.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.kuz.common.dto.OrderDto;
import ru.kuz.userservice.dto.UserDto;
import ru.kuz.userservice.service.OrderServiceClient;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/persons")
@RequiredArgsConstructor
public class UserController {

    private final OrderServiceClient orderServiceClient;

    @GetMapping("/{id}/order")
    public UserDto getUserWithMonoOrder(@PathVariable Long id) {
        // Получаем заказы пользователя из OrderService
        OrderDto order = orderServiceClient.getOrder(id);

        // Формируем ответ
        return new UserDto(
                id,
                "Иван Петров",
                "ivan@example.com",
                List.of(order)
        );
    }

    @GetMapping("/{id}")
    public UserDto getUserWithFluxOrders(@PathVariable Long id) {
        // Получаем заказы пользователя из OrderService
        List<OrderDto> orders = orderServiceClient.getOrdersByUser(id);

        // Формируем ответ
        return new UserDto(
                id,
                "Иван Петров",
                "ivan@example.com",
                orders
        );
    }

}