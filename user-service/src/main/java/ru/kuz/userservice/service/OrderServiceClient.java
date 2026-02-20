package ru.kuz.userservice.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import ru.kuz.common.dto.OrderDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceClient {

    private final WebClient orderServiceWebClient;

    public OrderDto getOrder(Long orderId) {
        return orderServiceWebClient.get()
                .uri("/" + orderId)
                .retrieve()
                .bodyToMono(OrderDto.class)
                .block();
    }

    public List<OrderDto> getOrdersByUser(Long userId) {
        return orderServiceWebClient.get()
                .uri("/user/" + userId)
                .retrieve()
                .bodyToFlux(OrderDto.class)
                .collectList()
                .block();
    }


}
