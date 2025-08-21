package dev.black.blackthequerest.dto;

import lombok.Data;

@Data
public class UserUpdateRequestDto {
    private String lastName;
    private String firstName;
    private String email;
}
