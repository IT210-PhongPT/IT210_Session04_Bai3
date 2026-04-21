package com.restaurant.bai3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bai3")
public class OrderController {

    // Cách A: Truyền ID qua URI Path → dùng @PathVariable
    // URL mẫu: GET /bai3/orders/5
    @GetMapping("/orders/{id}")
    @ResponseBody
    public String getOrderDetail(@PathVariable int id) {
        return "Chi tiết đơn hàng số " + id;
    }
}