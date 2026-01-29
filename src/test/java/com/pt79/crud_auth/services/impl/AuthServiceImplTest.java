package com.pt79.crud_auth.services.impl;

import com.pt79.crud_auth.model.User;
import com.pt79.crud_auth.repositories.UserRepo;
import com.pt79.crud_auth.security.JwtTokenProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceImplTest {

    @Mock
    private UserRepo userRepo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtTokenProvider jwtTokenProvider;

    @InjectMocks
    private AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Initialize the mocks
    }

    @Test
    void testAuthenticate_Success() {
        // Arrange
        String email = "test@example.com";
        String password = "password123";
        String hashedPassword = "hashedPassword123";
        User mockUser = new User();
        mockUser.setEmail(email);
        mockUser.setPassword(hashedPassword);

        when(userRepo.findByEmail(email)).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches(password, hashedPassword)).thenReturn(true);
        when(jwtTokenProvider.generateToken(email)).thenReturn("mock-jwt-token");

        // Act
        String token = authService.authenticate(email, password);

        // Assert
        assertEquals("mock-jwt-token", token);
        verify(userRepo, times(1)).findByEmail(email);
        verify(passwordEncoder, times(1)).matches(password, hashedPassword);
        verify(jwtTokenProvider, times(1)).generateToken(email);
    }

    @Test
    void testAuthenticate_InvalidPassword() {
        // Arrange
        String email = "test@example.com";
        String password = "wrongPassword";
        String hashedPassword = "hashedPassword123";
        User mockUser = new User();
        mockUser.setEmail(email);
        mockUser.setPassword(hashedPassword);

        when(userRepo.findByEmail(email)).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches(password, hashedPassword)).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> authService.authenticate(email, password));
        assertEquals("Invalid password", exception.getMessage());
    }

    @Test
    void testRegisterUser_Success() {
        // Arrange
        String email = "newuser@example.com";
        String plainPassword = "password123";
        String hashedPassword = "hashedPassword123";

        when(userRepo.findByEmail(email)).thenReturn(Optional.empty());
        when(passwordEncoder.encode(plainPassword)).thenReturn(hashedPassword);

        // Act
        authService.registerUser(email, plainPassword);

        // Assert
        verify(userRepo, times(1)).save(any(User.class));
    }

    @Test
    void testRegisterUser_UserAlreadyExists() {
        // Arrange
        String email = "existinguser@example.com";
        String plainPassword = "password123";
        User existingUser = new User();
        existingUser.setEmail(email);

        when(userRepo.findByEmail(email)).thenReturn(Optional.of(existingUser));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> authService.registerUser(email, plainPassword));
        assertEquals("User already exists", exception.getMessage());
    }
}
