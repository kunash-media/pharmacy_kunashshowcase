package com.kunash.pharmacy.service;

import com.kunash.pharmacy.dto.request.ExchangeRequestDto;
import com.kunash.pharmacy.dto.request.OrderRequestDto;
import com.kunash.pharmacy.dto.response.OrderResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {

    OrderResponseDto createOrder(OrderRequestDto orderRequestDto);
    OrderResponseDto getOrderById(Long orderId);
    Page<OrderResponseDto> getAllOrders(Pageable pageable);
    OrderResponseDto updateOrder(Long orderId, OrderRequestDto orderRequestDto);
    OrderResponseDto patchOrder(Long orderId, OrderRequestDto orderRequestDto);
    void deleteOrder(Long orderId);

    OrderResponseDto cancelOrder(Long orderId);

    Page<OrderResponseDto> getOrdersByUserId(Long userId, Pageable pageable);

    OrderResponseDto requestExchange(Long orderItemId, ExchangeRequestDto exchangeRequestDto);
}
