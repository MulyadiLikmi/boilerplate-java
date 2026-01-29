package com.pt79.crud_auth.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pt79.crud_auth.constants.ApiPaths;
import com.pt79.crud_auth.dto.request.AddCustomerRequest;
import com.pt79.crud_auth.dto.request.EditCustomerRequest;
import com.pt79.crud_auth.model.Customer;
import com.pt79.crud_auth.services.ICustomerService;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.CUSTOMERS)
@Tag(name = "API Customer", description = "API untuk customer")
@SecurityRequirement(name = "bearerAuth")
public class CustomerController {

    @Autowired
    private ICustomerService customerService;

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> users = customerService.getAllCustomers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    // @GetMapping("/{id}")
    // public ResponseEntity<Customer> getCustomerById(@PathVariable String id) {
    // Customer user = customerService.getCustomerById(id);
    // return new ResponseEntity<>(user, HttpStatus.OK);
    // }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<Customer>> getCustomerById(@PathVariable String id) {
        Customer customer = customerService.getCustomerById(id);

        // Create HATEOAS links
        EntityModel<Customer> customerModel = EntityModel.of(
                customer,
                // Link diri sendiri
                linkTo(methodOn(CustomerController.class).getCustomerById(id)).withSelfRel(),
                // Link to the list of all customers
                linkTo(methodOn(CustomerController.class).getAllCustomers()).withRel("listAll"),
                // Optional: Link to add a new customer
                linkTo(methodOn(CustomerController.class).addCustomer(null)).withRel("add"),
                // Link to edit this customer
                linkTo(methodOn(CustomerController.class).editCustomer(id, null)).withRel("edit"),
                // Link to delete this customer
                linkTo(methodOn(CustomerController.class).deleteCustomer(id)).withRel("delete"));

        return ResponseEntity.ok(customerModel);
    }

    @PostMapping
    public ResponseEntity<Customer> addCustomer(@RequestBody AddCustomerRequest addCustomerRequest) {
        Customer savedUser = customerService.addCustomer(addCustomerRequest);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> editCustomer(@PathVariable String id,
            @RequestBody EditCustomerRequest editUserRequest) {
        Customer updatedUser = customerService.editCustomer(id, editUserRequest);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String id) {
        customerService.deleteCustomer(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
