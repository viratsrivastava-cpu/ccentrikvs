package com.virat.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.virat.entity.SalesOrder;
import com.virat.service.SalesOrderService;

@RestController
@RequestMapping("/orders")
public class SalesOrderController {

    @Autowired
    private SalesOrderService service;

    @PostMapping
    public SalesOrder saveOrder(@RequestBody SalesOrder order) {
        return service.saveOrder(order);
    }

    @GetMapping
    public List<SalesOrder> getAllOrders() {
        return service.getAllOrders();
    }

    @PutMapping("/{id}")
    public SalesOrder updateOrder(@PathVariable Long id,
                                  @RequestBody SalesOrder order) {
        return service.updateOrder(id, order);
    }

    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {
        service.deleteOrder(id);
        return "Order deleted";
    }
}