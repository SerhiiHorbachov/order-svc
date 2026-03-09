package com.ordering.controller;

import com.ordering.api.OrdersApi;
import com.ordering.dto.OrderResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class OrderController implements OrdersApi {

    @Override
    public ResponseEntity<OrderResponse> getOrderById(String id) {
        log.info("Getting order by id: {}", id);

        return ResponseEntity.ok(OrderResponse.builder()
                .id("some order")
                .status("some status")
                .build());
    }
}
