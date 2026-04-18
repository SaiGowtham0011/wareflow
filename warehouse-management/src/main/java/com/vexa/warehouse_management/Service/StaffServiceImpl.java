package com.vexa.warehouse_management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vexa.warehouse_management.Model.Staff;
import com.vexa.warehouse_management.Repository.StaffRepository;

@Service
public class StaffServiceImpl implements StaffService {

    @Autowired
    private StaffRepository repository;

    // Add staff
    @Override
    public Staff addStaff(Staff staff) {
        return repository.save(staff);
    }

    // Get all staff
    @Override
    public List<Staff> getAllStaff() {
        return repository.findAll();
    }

   

    // Get staff by designation
    @Override
    public List<Staff> getStaffByDesignation(String designation) {
        List<Staff> staffList = repository.findByDesignation(designation);
        if (staffList.isEmpty()) {
            throw new RuntimeException("No staff found with designation: " + designation);
        }
        return staffList;
    }

    // Update staff
    @Override
    public Staff updateStaff(Long id, Staff staff) {
        Staff existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found with id: " + id));

        existing.setDesignation(staff.getDesignation());
        existing.setShift(staff.getShift());
        existing.setPhoneNumber(staff.getPhoneNumber());
        existing.setUser(staff.getUser());
        existing.setAdmin(staff.getAdmin());

        return repository.save(existing);
    }

    // Delete staff
    @Override
    public Staff deleteStaff(Long id) {
        Staff existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found with id: " + id));

        repository.delete(existing);
        return existing;
    }
}