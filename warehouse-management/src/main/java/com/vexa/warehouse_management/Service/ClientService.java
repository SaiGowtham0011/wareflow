package com.vexa.warehouse_management.Service;

import java.util.List;
import com.vexa.warehouse_management.Model.Client;
import com.vexa.warehouse_management.Model.Product;

public interface ClientService{
	
	List<Product> getProductsOfCompany(String companyName);
	
	List<Client> getAllCompanies();
	
	Client addCompany(Client client);

    Long getStockOfCompany(String companyName);

    Client updateCompany(String companyName, Client client);

    Client deleteCompany(String companyName);
    Long getClientIdByCompanyName(String companyName);

} 
