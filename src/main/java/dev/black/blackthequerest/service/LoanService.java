package dev.black.blackthequerest.service;

import dev.black.blackthequerest.dto.LoanCreateRequestDto;
import dev.black.blackthequerest.dto.LoanDto;
import dev.black.blackthequerest.dto.LoanResponseDto;
import dev.black.blackthequerest.dto.LoanReturnRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Optional;

public interface LoanService {
    LoanResponseDto createLoan(LoanCreateRequestDto requestDto);
    LoanResponseDto returnLoan(Long loanId, LoanReturnRequestDto requestDto);
    void deleteLoan(Long id);
    Optional<LoanResponseDto> getLoanById(Long id);
    Page<LoanDto> searchLoans(
        Long bookId,
        Long userId,
        String status,
        LocalDate loanDateStart,
        LocalDate loanDateEnd,
        LocalDate dueDateStart,
        LocalDate dueDateEnd,
        LocalDate returnDateStart,
        LocalDate returnDateEnd,
        Pageable pageable
    );
}
