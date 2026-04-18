package com.vexa.warehouse_management.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@Entity
@Table(name = "clients")
@JsonIgnoreProperties({"products"})
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty("id") // 👈 Explicitly map the JSON "id" to this field
    private Long id;

    @Column(name = "CompanyName", unique = true)
    private String companyName;

    @Column(name = "Email", unique = true)
    private String companyEmail;

    @Column(name = "mobileNo", unique = true)
    private String companyPhone;

    @Column(name = "stock")
    private Long stock = 0L;

    @Column(name = "address", unique = true)
    private String address;

    // Client login account
    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    // MANY Clients → ONE Admin
    @ManyToOne
    @JoinColumn(name = "admin_id")
    @JsonIgnore
    private User admin;

    // ONE Client → MANY Products
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Product> products;

    public Client() {}

    // 🔹 Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyEmail() {
        return companyEmail;
    }

    public void setCompanyEmail(String companyEmail) {
        this.companyEmail = companyEmail;
    }

    public String getCompanyPhone() {
        return companyPhone;
    }

    public void setCompanyPhone(String companyPhone) {
        this.companyPhone = companyPhone;
    }

    public Long getStock() {
        return stock;
    }

    public void setStock(Long stock) {
        this.stock = stock;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", companyName='" + companyName + '\'' +
                ", contactEmail='" + companyEmail + '\'' +
                ", companyStock='" + stock + '\'' +
                '}';
    }
}