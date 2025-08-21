package dev.black.blackthequerest.mapper;

import dev.black.blackthequerest.dto.LoanCreateRequestDto;
import dev.black.blackthequerest.dto.LoanDto;
import dev.black.blackthequerest.dto.LoanResponseDto;
import dev.black.blackthequerest.dto.LoanReturnRequestDto;
import dev.black.blackthequerest.entity.Loan;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {
    public LoanDto toDto(Loan loan) {
        if (loan == null) return null;
        LoanDto dto = new LoanDto();
        dto.setId(loan.getId());
        dto.setBookId(loan.getBook() != null ? loan.getBook().getId() : null);
        dto.setUserId(loan.getUser() != null ? loan.getUser().getId() : null);
        dto.setLoanDate(loan.getLoanDate());
        dto.setDueDate(loan.getDueDate());
        dto.setReturnDate(loan.getReturnDate());
        dto.setStatus(loan.getStatus() != null ? loan.getStatus().name() : null);
        return dto;
    }

    public Loan fromCreateRequestToEntity(LoanCreateRequestDto dto) {
        if (dto == null) return null;
        Loan loan = new Loan();
        loan.setLoanDate(dto.getLoanDate());
        loan.setDueDate(dto.getDueDate());
        // Book and User must be set in the service layer
        return loan;
    }

    public void updateReturnDate(Loan loan, LoanReturnRequestDto dto) {
        if (loan == null || dto == null) return;
        loan.setReturnDate(dto.getReturnDate());
    }

    public LoanResponseDto toResponseDto(Loan loan) {
        if (loan == null) return null;
        LoanResponseDto dto = new LoanResponseDto();
        dto.setId(loan.getId());
        dto.setBookId(loan.getBook() != null ? loan.getBook().getId() : null);
        dto.setUserId(loan.getUser() != null ? loan.getUser().getId() : null);
        dto.setLoanDate(loan.getLoanDate());
        dto.setDueDate(loan.getDueDate());
        dto.setReturnDate(loan.getReturnDate());
        dto.setStatus(loan.getStatus() != null ? loan.getStatus().name() : null);
        return dto;
    }
}
