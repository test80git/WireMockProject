package ru.kuz.userservice.controller;


import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.kuz.common.dto.OrderDto;
import ru.kuz.common.exception.ResourceNotFoundException;
import ru.kuz.userservice.dto.UserDto;
import ru.kuz.userservice.service.OrderServiceClient;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/persons")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private static List<UserDto> usersRepository = new ArrayList<>();

    @PostConstruct
    private static void setUpOrdersRepository() {
        usersRepository.add(new UserDto(1L, "Tom", "tom@ya.com", new ArrayList<>()));
        usersRepository.add(new UserDto(2L, "Masha", "ma@ya.com", new ArrayList<>()));
        usersRepository.add(new UserDto(3L, "Oleg", "oleggg@ya.ru", new ArrayList<>()));
    }

    private final OrderServiceClient orderServiceClient;

    @GetMapping("/{id}/order")
    public ResponseEntity<UserDto> getUserWithMonoOrder(@PathVariable Long id) {
        // Получаем заказы пользователя из OrderService
        UserDto userDto = null;
        try {
            userDto = usersRepository.get(id.intValue() - 1);
            if (userDto == null) {
                throw new ResourceNotFoundException("Пользователь не найден. Заказ не ищем");
            }
            List<OrderDto> orders = orderServiceClient.getOrdersByUser(id);
            userDto.setOrders(orders);
            // Формируем ответ
        } catch (IndexOutOfBoundsException e) {
            log.error("Не найден пользователь по идентификатору {} - {}", id, e.getMessage());
            throw new ResourceNotFoundException("Пользователь с id " + id + " не найден. Заказ не ищем!");
        }
        return ResponseEntity.ok(userDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) throws ResourceNotFoundException {
        // Получаем заказы пользователя из OrderService
        UserDto userDto = null;
        try {
            userDto = usersRepository.get(id.intValue() - 1);
            if (userDto == null) {
                throw new ResourceNotFoundException("Пользователь не найден");
            }
            userDto.setOrders(null);
            // Формируем ответ
        } catch (IndexOutOfBoundsException e) {
            log.error("Не найден пользователь по идентификатору {} - {}", id, e.getMessage());
            throw new ResourceNotFoundException("Пользователь с id " + id + " не найден");
        }
        return ResponseEntity.ok(userDto);
    }

    @PostMapping
    public ResponseEntity<UserDto> creatUser(@RequestBody UserDto userDto) {
        userDto.setId((long) usersRepository.size() + 1);
        boolean add = usersRepository.add(userDto);
        log.info("Create order {}", userDto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

}