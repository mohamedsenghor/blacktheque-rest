package dev.black.blackthequerest.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LoanCreateRequestDto {
    private String bookIsbn;
    private Long userId;
    private LocalDate loanDate;
    private LocalDate dueDate;
}
