package dev.black.blackthequerest.dto;

import lombok.Data;

@Data
public class UserCreateRequestDto {
    private String lastName;
    private String firstName;
    private String email;
}
