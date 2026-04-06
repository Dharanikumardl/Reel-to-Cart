package com.reeltocart.web;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
public class SystemController {

    @GetMapping("/api/system/ping")
    @Operation(summary = "Health ping endpoint")
    public Map<String, Object> ping() {
        return Map.of(
                "service", "ai-reel-to-cart-backend",
                "status", "ok",
                "timestamp", Instant.now().toString()
        );
    }
}
