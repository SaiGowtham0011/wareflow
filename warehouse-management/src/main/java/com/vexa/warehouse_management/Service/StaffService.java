package com.vexa.warehouse_management.Service;

import java.util.List;
import com.vexa.warehouse_management.Model.Staff;

public interface StaffService {

    // Add new staff
    Staff addStaff(Staff staff);

    // Get all staff
    List<Staff> getAllStaff();

    // Get staff under a specific admin
    //List<Staff> getStaffByAdmin(Long adminId);

    // Get staff by user (login mapping)
   // Staff getStaffByUser(Long userId);

    // Get staff by designation (Picker, Packer, etc.)
    List<Staff> getStaffByDesignation(String designation);

    // Update staff details
    Staff updateStaff(Long id, Staff staff);

    // Delete staff
    Staff deleteStaff(Long id);
}
//