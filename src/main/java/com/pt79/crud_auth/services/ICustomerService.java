package com.pt79.crud_auth.services;

import com.pt79.crud_auth.dto.request.AddCustomerRequest;
import com.pt79.crud_auth.dto.request.EditCustomerRequest;
import com.pt79.crud_auth.model.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ICustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(String id);
    Customer addCustomer(AddCustomerRequest request);
    Customer editCustomer(String id, EditCustomerRequest request);
    void deleteCustomer(String id);
}

