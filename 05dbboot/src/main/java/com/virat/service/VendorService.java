package com.virat.service;

import com.virat.entities.Vendor;
import com.virat.repository.IVendorPersistence;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendorService {

    @Autowired
    private IVendorPersistence repository;

    public Vendor save(Vendor vendor){
        return repository.save(vendor);
    }

    public List<Vendor> getAll(){
        return repository.findAll();
    }

    public Vendor getById(Long id){
        return repository.findById(id).orElse(null);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}