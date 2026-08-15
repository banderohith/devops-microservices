package com.example.order_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/orders")
    public String orders() {
        return "Order Service Running!";
    }
    @GetMapping("/orders111")
    public String orders111() {
        return "runnnng??!!!!!!!!!!";
    }
    
}
