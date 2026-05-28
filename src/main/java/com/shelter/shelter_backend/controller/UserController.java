package com.shelter.shelter_backend.controller;

import com.shelter.shelter_backend.dto.response.UserDto;
import com.shelter.shelter_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * Получить всех клиентов (только сотрудники и админы)
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    public ResponseEntity<List<UserDto>> getAllClients() {
        return ResponseEntity.ok(userService.getAllClients());
    }

    /**
     * Получить информацию о текущем авторизованном пользователе
     */
    @GetMapping("/me")
    public ResponseEntity<UserDto> getCurrentUser(Authentication authentication) {
        String email = authentication.getName(); // email из JWT
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }
}