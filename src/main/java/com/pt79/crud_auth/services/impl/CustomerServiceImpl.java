package com.pt79.crud_auth.services.impl;

import com.pt79.crud_auth.dto.request.AddCustomerRequest;
import com.pt79.crud_auth.dto.request.EditCustomerRequest;
import com.pt79.crud_auth.exceptions.CustomerNotFoundException;
import com.pt79.crud_auth.model.Customer;
import com.pt79.crud_auth.repositories.CustomerRepo;
import com.pt79.crud_auth.services.ICustomerService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CustomerServiceImpl implements ICustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(String id) {
        return customerRepo.findById(id)
                // .orElseThrow(() -> new NoSuchElementException("User with ID " + id + " not found."));
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public Customer addCustomer(AddCustomerRequest addUserRequest) {
        // Map AddUserRequest to User entity
        Customer user = new Customer();
        user.setId(addUserRequest.getId());
        user.setName(addUserRequest.getName());
        user.setEmail(addUserRequest.getEmail());
        user.setPhone(addUserRequest.getPhone());
        return customerRepo.save(user);
    }

    public Customer editCustomer(String id, EditCustomerRequest editCustomerRequest) {
        Customer existingCustomer = customerRepo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("User with ID " + id + " not found."));

                existingCustomer.setName(editCustomerRequest.getName());
                existingCustomer.setEmail(editCustomerRequest.getEmail());
                existingCustomer.setPhone(editCustomerRequest.getPhone());

        return customerRepo.save(existingCustomer);
    }

    public void deleteCustomer(String id) {
        customerRepo.deleteById(id);
    }
}
