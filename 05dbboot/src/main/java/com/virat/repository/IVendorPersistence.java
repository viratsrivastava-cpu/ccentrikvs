package com.virat.repository;

import com.virat.entities.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IVendorPersistence extends JpaRepository<Vendor, Long> {
}