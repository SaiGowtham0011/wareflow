package com.vexa.warehouse_management.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String designation;
    private String shift;
    private String phoneNumber;

    // Staff login account
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // MANY Staff → ONE Admin
    @ManyToOne
    @JoinColumn(name = "admin_id")
    private User admin;
    
    public Staff() {}

    // 🔹 Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        this.shift = shift;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getAdmin() {
        return admin;
    }

    public void setAdmin(User admin) {
        this.admin = admin;
    }
    
    @Override
    public String toString() {
        return "Staff{" +
                "id=" + id +
                ", designation='" + designation + '\'' +
                ", shift='" + shift + '\'' +
                '}';
    }
}