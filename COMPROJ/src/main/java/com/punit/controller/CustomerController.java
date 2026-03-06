package com.punit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.punit.entities.Customer;
import com.punit.service.CustomerService;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin
public class CustomerController {

@Autowired
CustomerService service;

@GetMapping
public List<Customer> getAll(){
return service.getAllCustomers();
}

@GetMapping("/{id}")
public Customer getById(@PathVariable Long id){
return service.getCustomerById(id);
}

@PostMapping
public Customer save(@RequestBody Customer c){
return service.saveCustomer(c);
}

@PutMapping("/{id}")
public Customer update(@PathVariable Long id,@RequestBody Customer c){
c.setCustomerId(id);
return service.updateCustomer(c);
}

@DeleteMapping("/{id}")
public void delete(@PathVariable Long id){
service.deleteCustomer(id);
}

}