package com.vexa.warehouse_management.Repository;

import com.vexa.warehouse_management.Model.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StaffRepository extends JpaRepository<Staff, Long> {

    // Get all staff under an admin
    List<Staff> findByAdminId(Long adminId);

    // Find staff using user id
    Staff findByUserId(Long userId);

    // Find by designation (Picker, Packer, etc.)
    List<Staff> findByDesignation(String designation);
}