package dev.black.blackthequerest.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LoanReturnRequestDto {
    private LocalDate returnDate;
}
