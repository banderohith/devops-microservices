package com.example.payment_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/payments")
    public String payments() {
        return "Payment Service Running!";
    }

    @GetMapping("/card")
    public String card() {
        return "Card Service Running!";
    }
}