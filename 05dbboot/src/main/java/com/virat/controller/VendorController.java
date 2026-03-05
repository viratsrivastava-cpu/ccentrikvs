package com.virat.controller;

import com.virat.entities.Vendor;
import com.virat.service.VendorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendor")
public class VendorController {

    @Autowired
    private VendorService service;

    @PostMapping
    public Vendor saveVendor(@RequestBody Vendor vendor){
        return service.save(vendor);
    }

    @GetMapping
    public List<Vendor> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Vendor getById(@PathVariable Long id){
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}