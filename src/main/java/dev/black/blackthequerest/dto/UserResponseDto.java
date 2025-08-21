package dev.black.blackthequerest.dto;

import lombok.Data;

@Data
public class UserResponseDto {
    private Long id;
    private String lastName;
    private String firstName;
    private String email;
}
