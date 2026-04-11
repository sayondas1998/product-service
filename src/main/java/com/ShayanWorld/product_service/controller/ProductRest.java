package com.ShayanWorld.product_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductRest {

    @GetMapping("/product")
    public String getProductName() {
        return "Checking git commit in product";
    }
}
