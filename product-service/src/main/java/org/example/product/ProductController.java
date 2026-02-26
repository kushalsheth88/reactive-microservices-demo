package org.example.product;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class ProductController {

    @GetMapping("/product-info")
    public Mono<String> getProductInfo() {
        // Simulate real product data
        return Mono.just("Premium Wireless Headphones – $149.99 | In stock | 4.8 ★★★★☆");
    }
}