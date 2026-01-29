package com.pt79.crud_auth.services;

public interface IAuthService {

    /**
     * Authenticates a user with the given email and password.
     * 
     * @param email the user's email
     * @param password the user's plain-text password
     * @return a JWT token if authentication is successful
     */
    String authenticate(String email, String password);

    /**
     * Registers a new user with the given email and plain password.
     * 
     * @param email the user's email
     * @param plainPassword the user's plain-text password
     */
    void registerUser(String email, String plainPassword);
}
