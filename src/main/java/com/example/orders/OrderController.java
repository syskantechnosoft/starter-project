package com.example.orders;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @GetMapping("/api/orders/health")
    public Map<String, Object> health() {
        return Map.of("service", "orders-api", "status", "UP");
    }
}
