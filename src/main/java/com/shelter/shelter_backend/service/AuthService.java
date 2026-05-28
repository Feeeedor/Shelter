package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.dto.request.LoginRequest;
import com.shelter.shelter_backend.dto.request.RegisterRequest;
import com.shelter.shelter_backend.dto.response.AuthResponse;
import com.shelter.shelter_backend.entity.Client;
import com.shelter.shelter_backend.entity.User;
import com.shelter.shelter_backend.repository.ClientRepository;
import com.shelter.shelter_backend.repository.UserRepository;
import com.shelter.shelter_backend.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final ClientRepository clientRepository;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("ROLE_CLIENT")
                .build();
        user = userRepository.save(user);

        // Создаём клиента
        Client client = Client.builder()
                .user(user)
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .registrationDate(LocalDate.now())
                .build();
        clientRepository.save(client);

        String token = jwtService.generateToken(user.getEmail(), user.getRole());
        return AuthResponse.builder()
                .token(token)
                .userId(user.getId())   // ✅ добавлено
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole())
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        String token = jwtService.generateToken(user.getEmail(), user.getRole());
        return AuthResponse.builder()
                .token(token)
                .userId(user.getId())   // ✅ добавлено
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole())
                .build();
    }
}