package dev.black.blackthequerest.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LoanDto {
    private Long id;
    private Long bookId;
    private Long userId;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String status;
}
