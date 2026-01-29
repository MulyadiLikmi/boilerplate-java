package com.pt79.crud_auth.controllers;

import com.pt79.crud_auth.constants.ApiPaths;
import com.pt79.crud_auth.dto.request.LoginRequest;
import com.pt79.crud_auth.dto.request.RegisterRequest;
import com.pt79.crud_auth.services.IAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiPaths.AUTH)
public class AuthController {

    @Autowired
    private IAuthService authService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        String token = authService.authenticate(loginRequest.getEmail(), loginRequest.getPassword());
        return new ResponseEntity<>(token, HttpStatus.OK);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        authService.registerUser(request.getEmail(), request.getPassword());
        return ResponseEntity.ok("User registered successfully");
    }
}
