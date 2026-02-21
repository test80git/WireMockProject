package ru.kuz.orderservice.controller;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.kuz.common.dto.OrderDto;
import ru.kuz.common.exception.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@Slf4j
public class OrderController {

    private static List<OrderDto> ordersRepository = new ArrayList<>();

    @PostConstruct
    private static void setUpOrdersRepository() {
        ordersRepository.add(new OrderDto(1L, 1L, "Notebook", 2, 17500, "CREATED"));
        ordersRepository.add(new OrderDto(2L, 2L, "Phone", 2, 65000, "CREATED"));
        ordersRepository.add(new OrderDto(3L, 3L, "TV", 2, 45499, "CREATED"));
    }

    @GetMapping
    public ResponseEntity<List<OrderDto>> getOrders() {
        // Имитация ответа от сервиса заказов
        log.info("Get orders");
        return ResponseEntity.ok(ordersRepository);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> getOrder(@PathVariable Long id) throws ResourceNotFoundException {
        // Имитация ответа от сервиса заказов
        OrderDto orderDto = null;
        try {
            log.info("Get order by id {}", id);
            orderDto = ordersRepository.get(Math.toIntExact(id)-1);
            if (orderDto == null) {
                throw new ResourceNotFoundException("Заказ не найден");
            }
        } catch (IndexOutOfBoundsException e) {
            log.error("Не найден заказ по идентификатору {} - {}", id, e.getMessage());
            throw new ResourceNotFoundException(e.getMessage());
        }
        return ResponseEntity.ok(orderDto);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderDto>> getOrdersByUser(@PathVariable Long userId) {
        log.info("Get orders by user {}", userId);
        List<OrderDto> orderDtos = ordersRepository.stream().filter(uId -> uId.getUserId() == userId).toList();
        if(orderDtos == null || orderDtos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(orderDtos);
    }

    @PostMapping
    public ResponseEntity<OrderDto> createOrder(@RequestBody OrderDto orderDto) {
        orderDto.setId((long) ordersRepository.size() + 1);
        boolean add = ordersRepository.add(orderDto);
        log.info("Create order {}", orderDto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<OrderDto> updateOrder(@RequestBody OrderDto orderDtoUpdated) {
        log.info("Update orderUpdated = {}", orderDtoUpdated);
        int index = orderDtoUpdated.getId().intValue() - 1;
        log.info("Update order index = {}", index);
        ordersRepository.set(index, orderDtoUpdated);
        return new ResponseEntity<OrderDto>(HttpStatus.UPGRADE_REQUIRED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable Long id) {
        log.info("Delete order {}", id);
        OrderDto orderDto = ordersRepository.get(id.intValue() - 1);
        ordersRepository.remove(orderDto);
        return ResponseEntity.noContent().build();
    }

}
