package com.virat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.virat.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

}