package com.punit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.punit.entities.Customer;
import com.punit.repository.ICustomerPersistence;

@Service
public class CustomerService {

    @Autowired
    private ICustomerPersistence repo;

    public List<Customer> getAllCustomers(){
        return repo.findAll();
    }

    public Customer getCustomerById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Customer saveCustomer(Customer c){
        return repo.save(c);
    }

    public Customer updateCustomer(Customer c){
        return repo.save(c);
    }

    public void deleteCustomer(Long id){
        repo.deleteById(id);
    }

}