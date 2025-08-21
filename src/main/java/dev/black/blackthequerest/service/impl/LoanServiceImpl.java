package dev.black.blackthequerest.service.impl;

import dev.black.blackthequerest.dto.*;
import dev.black.blackthequerest.entity.Loan;
import dev.black.blackthequerest.exception.EntityNotFoundException;
import dev.black.blackthequerest.mapper.BookMapper;
import dev.black.blackthequerest.mapper.LoanMapper;
import dev.black.blackthequerest.mapper.UserMapper;
import dev.black.blackthequerest.repository.LoanRepository;
import dev.black.blackthequerest.service.BookService;
import dev.black.blackthequerest.service.LoanService;
import dev.black.blackthequerest.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Service
@Transactional
public class LoanServiceImpl implements LoanService {
    private final LoanRepository loanRepository;
    private final LoanMapper loanMapper;
    private final UserMapper userMapper;
    private BookService bookService;
    private BookMapper bookMapper;
    private UserService userService;

    @Autowired
    public LoanServiceImpl(LoanRepository loanRepository, LoanMapper loanMapper, BookService bookService, BookMapper bookMapper, UserService userService, UserMapper userMapper) {
        this.loanRepository = loanRepository;
        this.loanMapper = loanMapper;
        this.bookService = bookService;
        this.bookMapper = bookMapper;
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @Override
    public LoanResponseDto createLoan(LoanCreateRequestDto requestDto) {
        if (requestDto == null) throw new IllegalArgumentException("No information provided");
        if (requestDto.getBookIsbn() == null || requestDto.getUserId() == null || requestDto.getLoanDate() == null || requestDto.getDueDate() == null) {
            throw new IllegalArgumentException("All fields are required");
        }
        Loan loan = loanMapper.fromCreateRequestToEntity(requestDto);

        BookResponseDto bookResponseDto = bookService.getBookByIsbn(requestDto.getBookIsbn())
        .orElseThrow(() -> new EntityNotFoundException("Book not found with ISBN: " + requestDto.getBookIsbn()));
        loan.setBook(bookMapper.fromResponseToEntity(bookResponseDto));

        UserResponseDto userResponseDto = userService.getUserById(requestDto.getUserId()).orElseThrow(() -> new EntityNotFoundException("User not found with id: " + requestDto.getUserId()));
        loan.setUser(userMapper.fromResponseToEntity(userResponseDto));

        Loan saved = loanRepository.save(loan);
        return loanMapper.toResponseDto(saved);
    }

    @Override
    public LoanResponseDto returnLoan(Long loanId, LoanReturnRequestDto requestDto) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new EntityNotFoundException("Loan not found with id: " + loanId));
        loanMapper.updateReturnDate(loan, requestDto);
        loan.setStatus(Loan.LoanStatus.RETURNED);
        Loan updated = loanRepository.save(loan);
        return loanMapper.toResponseDto(updated);
    }

    @Override
    public void deleteLoan(Long id) {
        loanRepository.deleteById(id);
    }

    @Override
    public Optional<LoanResponseDto> getLoanById(Long id) {
        return loanRepository.findById(id).map(loanMapper::toResponseDto);
    }

    @Override
    public Page<LoanDto> searchLoans(
            Long bookId,
            Long userId,
            String status,
            LocalDate loanDateStart,
            LocalDate loanDateEnd,
            LocalDate dueDateStart,
            LocalDate dueDateEnd,
            LocalDate returnDateStart,
            LocalDate returnDateEnd,
            Pageable pageable) {
        Page<Loan> loans = loanRepository.searchLoans(
            bookId,
            userId,
            (status == null || status.isEmpty()) ? null : status,
            loanDateStart,
            loanDateEnd,
            dueDateStart,
            dueDateEnd,
            returnDateStart,
            returnDateEnd,
            pageable
        );
        return loans.map(loanMapper::toDto);
    }
}
