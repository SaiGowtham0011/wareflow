package com.vexa.warehouse_management.Repository;

import com.vexa.warehouse_management.Model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByCompanyName(String companyName);

    Client findByUserId(Long userId);
}