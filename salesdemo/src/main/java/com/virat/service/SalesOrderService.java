package com.virat.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.virat.entity.SalesOrder;
import com.virat.repository.SalesOrderRepository;

@Service
public class SalesOrderService {

    @Autowired
    private SalesOrderRepository repository;

    public SalesOrder saveOrder(SalesOrder order) {
        return repository.save(order);
    }

    public List<SalesOrder> getAllOrders() {
        return repository.findAll();
    }

    public SalesOrder updateOrder(Long id, SalesOrder order) {
        SalesOrder o = repository.findById(id).get();
        o.setProduct(order.getProduct());
        o.setQuantity(order.getQuantity());
        return repository.save(o);
    }

    public void deleteOrder(Long id) {
        repository.deleteById(id);
    }
}