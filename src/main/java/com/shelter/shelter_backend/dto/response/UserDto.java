package com.shelter.shelter_backend.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private String role; // "CLIENT", "EMPLOYEE", "ADMIN"
}