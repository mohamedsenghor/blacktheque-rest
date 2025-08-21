package dev.black.blackthequerest.controller;

import dev.black.blackthequerest.dto.LoanCreateRequestDto;
import dev.black.blackthequerest.dto.LoanDto;
import dev.black.blackthequerest.dto.LoanResponseDto;
import dev.black.blackthequerest.dto.LoanReturnRequestDto;
import dev.black.blackthequerest.exception.EntityNotFoundException;
import dev.black.blackthequerest.exception.LoanAlreadyReturnedException;
import dev.black.blackthequerest.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/loans")
public class LoanController {
    private final LoanService loanService;

    @Autowired
    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public ResponseEntity<LoanResponseDto> createLoan(@RequestBody LoanCreateRequestDto requestDto) {
        LoanResponseDto responseDto = loanService.createLoan(requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<LoanResponseDto> returnLoan(@PathVariable Long id, @RequestBody LoanReturnRequestDto requestDto) {
        try {
            LoanResponseDto responseDto = loanService.returnLoan(id, requestDto);
            return ResponseEntity.ok(responseDto);
        } catch (IllegalStateException e) {
            throw new LoanAlreadyReturnedException("Loan already returned for id: " + id);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Long id) {
        loanService.deleteLoan(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponseDto> getLoanById(@PathVariable Long id) {
        LoanResponseDto responseDto = loanService.getLoanById(id)
                .orElseThrow(() -> new EntityNotFoundException("Loan not found with id: " + id));
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping
    public ResponseEntity<Page<LoanDto>> searchLoans(
            @RequestParam(required = false) Long bookId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate loanDateStart,
            @RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate loanDateEnd,
            @RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate dueDateStart,
            @RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate dueDateEnd,
            @RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate returnDateStart,
            @RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate returnDateEnd,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<LoanDto> dtoPage = loanService.searchLoans(
            bookId,
            userId,
            status,
            loanDateStart,
            loanDateEnd,
            dueDateStart,
            dueDateEnd,
            returnDateStart,
            returnDateEnd,
            pageable
        );
        return ResponseEntity.ok(dtoPage);
    }
}
