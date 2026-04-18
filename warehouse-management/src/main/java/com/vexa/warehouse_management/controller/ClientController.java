package com.vexa.warehouse_management.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.vexa.warehouse_management.Model.Product;
import com.vexa.warehouse_management.Model.Client;
import com.vexa.warehouse_management.Service.ClientService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private ClientService clientService;

    // 1. Get all companies
    @GetMapping("/getcompanies")
    public List<Client> getAllCompanies() {
        return clientService.getAllCompanies();
    }

    // 2. Get products of a company
    @GetMapping("/{companyName}/products")
    public List<Product> getProductsOfCompany(@PathVariable String companyName) {
        return clientService.getProductsOfCompany(companyName);
    }

    // 3. Add a new company
    @PostMapping("/addcompany")
    public Client addCompany(@RequestBody Client client) {
        return clientService.addCompany(client);
    }

    // 4. Get stock of a company
    @GetMapping("/{companyName}/stock")
    public Long getStockOfCompany(@PathVariable String companyName) {
        return clientService.getStockOfCompany(companyName);
    }

    // 5. Update company
    @PutMapping("/{companyName}")
    public Client updateCompany(@PathVariable String companyName,
                                @RequestBody Client client) {
        return clientService.updateCompany(companyName, client);
    }

    // 6. Delete company
    @DeleteMapping("/{companyName}")
    public Client deleteCompany(@PathVariable String companyName) {
        return clientService.deleteCompany(companyName);
    }

    @GetMapping("/{companyName}/id")
    public Long getClientId(@PathVariable String companyName) {
        return clientService.getClientIdByCompanyName(companyName);
    }
}