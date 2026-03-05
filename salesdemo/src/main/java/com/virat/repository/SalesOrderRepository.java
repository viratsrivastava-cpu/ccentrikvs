package com.virat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.virat.entity.SalesOrder;

public interface SalesOrderRepository extends JpaRepository<SalesOrder, Long>{

}