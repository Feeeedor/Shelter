package com.shelter.shelter_backend.service;

import com.shelter.shelter_backend.dto.response.UserDto;
import com.shelter.shelter_backend.entity.User;
import com.shelter.shelter_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    /**
     * Получить всех клиентов (роль CLIENT)
     */
    public List<UserDto> getAllClients() {
        return userRepository.findByRole("CLIENT")
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Получить пользователя по email (для /me и других нужд)
     */
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Пользователь с email " + email + " не найден"));
        return toDto(user);
    }

    /**
     * Маппинг Entity -> DTO
     */
    private UserDto toDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .address(user.getAddress())
                .role(user.getRole())
                .build();
    }
}