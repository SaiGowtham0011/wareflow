package com.vexa.warehouse_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vexa.warehouse_management.Model.Staff;
import com.vexa.warehouse_management.Service.StaffService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/staff")
public class StaffController {

    @Autowired
    private StaffService service;

    @PostMapping("/addstaff")
    public Staff addStaff(@RequestBody Staff staff) {
        return service.addStaff(staff);
    }

    @GetMapping("/getstaff")
    public List<Staff> getAllStaff() {
        return service.getAllStaff();
    }

    @GetMapping("/designation/{designation}")
    public List<Staff> getStaffByDesignation(@PathVariable String designation) {
        return service.getStaffByDesignation(designation);
    }

    @PutMapping("/{id}")
    public Staff updateStaff(@PathVariable Long id, @RequestBody Staff staff) {
        return service.updateStaff(id, staff);
    }

    @DeleteMapping("/{id}")
    public Staff deleteStaff(@PathVariable Long id) {
        return service.deleteStaff(id);
    }
}