package com.pt79.crud_auth.services.impl;

import com.pt79.crud_auth.dto.request.AddCustomerRequest;
import com.pt79.crud_auth.exceptions.CustomerNotFoundException;
import com.pt79.crud_auth.model.Customer;
import com.pt79.crud_auth.repositories.CustomerRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CustomerServiceImplTest {

    @InjectMocks
    private CustomerServiceImpl customerService;

    @Mock
    private CustomerRepo customerRepo;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllCustomers() {
        // Arrange
        List<Customer> mockCustomers = new ArrayList<>();
        mockCustomers.add(new Customer("B01", "Budi", "budi@mail.com", "0000"));
        when(customerRepo.findAll()).thenReturn(mockCustomers);

        // Act
        List<Customer> customers = customerService.getAllCustomers();

        // Assert
        assertNotNull(customers);
        assertEquals(1, customers.size());
        assertEquals("Budi", customers.get(0).getName());
        assertEquals("budi@mail.com", customers.get(0).getEmail());
        assertEquals("0000", customers.get(0).getPhone());
    }

    @Test
    public void testGetCustomerById_Success() {
        // Arrange
        Customer mockCustomer = new Customer("C01", "Chandra", "chandra@mail.com", "1234567890");
        when(customerRepo.findById("C01")).thenReturn(Optional.of(mockCustomer));

        // Act
        Customer customer = customerService.getCustomerById("C01");

        // Assert
        assertNotNull(customer);
        assertEquals("Chandra", customer.getName());
        assertEquals("chandra@mail.com", customer.getEmail());
    }

    @Test
    public void testGetCustomerById_NotFound() {
        // Arrange
        when(customerRepo.findById("A01")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(CustomerNotFoundException.class, () -> customerService.getCustomerById("A01"));
    }

    @Test
    public void testAddCustomer() {
        // Arrange
        AddCustomerRequest addCustomerRequest = new AddCustomerRequest("E01", "Edward", "edward@mail.com", "010101");
        Customer mockCustomer = new Customer("E01", "Edward", "edward@mail.com", "010101");
        when(customerRepo.save(any(Customer.class))).thenReturn(mockCustomer);

        // Act
        Customer savedCustomer = customerService.addCustomer(addCustomerRequest);

        // Assert
        assertNotNull(savedCustomer);
        assertEquals("Edward", savedCustomer.getName());
    }

    @Test
    public void testDeleteCustomer() {
        // Act
        customerService.deleteCustomer("D01");

        // Assert
        verify(customerRepo, times(1)).deleteById("D01");
    }
}
