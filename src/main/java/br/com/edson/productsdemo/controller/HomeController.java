package br.com.edson.productsdemo.controller;

import br.com.edson.productsdemo.service.ProductService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.Map;

@RestController
public class HomeController {
    private final ProductService productService;

    @Value("${app.version}")
    private String appVersion;

    public HomeController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public Map<String, Object> home() {
        return Map.of(
                "app", "Spring Boot Products API",
                "version", appVersion,
                "java", Runtime.version().toString(),
                "message", "API de produtos rodando com Java 21",
                "products", productService.count(),
                "endpoints", Map.of(
                        "health", "/health",
                        "actuatorHealth", "/actuator/health",
                        "products", "/api/products"
                ),
                "timestamp", OffsetDateTime.now().toString()
        );
    }
}
