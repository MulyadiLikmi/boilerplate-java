package com.pt79.crud_auth.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pt79.crud_auth.model.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, String> {

}