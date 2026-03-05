package com.virat.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.virat.entity.Customer;
import com.virat.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer updateCustomer(Long id, Customer customer) {
        Customer c = repository.findById(id).get();
        c.setName(customer.getName());
        c.setEmail(customer.getEmail());
        return repository.save(c);
    }

    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }
}