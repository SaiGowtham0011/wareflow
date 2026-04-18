package com.vexa.warehouse_management.Service;

import java.util.List;

import com.vexa.warehouse_management.Model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vexa.warehouse_management.Model.Client;
import com.vexa.warehouse_management.Repository.ClientRepository;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository repository;

    @Override
    public Client addCompany(Client client) {
        return repository.save(client);
    }

    @Override
    public List<Client> getAllCompanies() {
        return repository.findAll();
    }

    @Override
    public Long getStockOfCompany(String companyName) {
        Client company = repository.findByCompanyName(companyName)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        return company.getStock();
    }

    @Override
    public List<Product> getProductsOfCompany(String companyName) {

        Client client = repository.findByCompanyName(companyName)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        return client.getProducts(); // ✅ correct
    }

    @Override
    public Client updateCompany(String companyName, Client client) {

        Client company = repository.findByCompanyName(companyName)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        company.setCompanyName(client.getCompanyName());
        company.setCompanyEmail(client.getCompanyEmail());
        company.setCompanyPhone(client.getCompanyPhone());
        company.setStock(client.getStock());
        company.setAddress(client.getAddress());

        return repository.save(company);
    }

    @Override
    public Client deleteCompany(String companyName) {

        Client company = repository.findByCompanyName(companyName)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        repository.delete(company);
        return company;
    }
    @Override
    public Long getClientIdByCompanyName(String companyName) {

        Client client = repository.findByCompanyName(companyName)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        return client.getId(); // 🔥 return id
    }
}