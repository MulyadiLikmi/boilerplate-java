package com.pt79.crud_auth.services.impl;

import com.pt79.crud_auth.model.User;
import com.pt79.crud_auth.repositories.UserRepo;
import com.pt79.crud_auth.security.JwtTokenProvider;
import com.pt79.crud_auth.services.IAuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements IAuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Autowired
    public AuthServiceImpl(UserRepo userRepo, PasswordEncoder passwordEncoder, JwtTokenProvider jwtTokenProvider) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public String authenticate(String email, String password) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtTokenProvider.generateToken(user.getEmail());
    }

    public void registerUser(String email, String plainPassword) {
        if (userRepo.findByEmail(email).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        // Membuat user baru dan enkripsi (hash) password
        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(plainPassword));

        // Simpan ke database
        userRepo.save(newUser);
    }
}
