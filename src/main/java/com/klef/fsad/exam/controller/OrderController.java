package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Order;
import com.klef.fsad.exam.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController 
{
    @Autowired
    private OrderService service;

    @PostMapping("/add")
    public Order addOrder(@RequestBody Order o)
    {
        return service.addOrder(o);
    }

    @GetMapping("/viewall")
    public List<Order> viewOrders()
    {
        return service.viewOrders();
    }
}