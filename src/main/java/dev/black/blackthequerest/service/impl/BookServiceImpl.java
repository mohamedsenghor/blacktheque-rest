package dev.black.blackthequerest.service.impl;

import dev.black.blackthequerest.dto.BookCreateRequestDto;
import dev.black.blackthequerest.dto.BookDto;
import dev.black.blackthequerest.dto.BookResponseDto;
import dev.black.blackthequerest.dto.BookUpdateRequestDto;
import dev.black.blackthequerest.entity.Book;
import dev.black.blackthequerest.entity.Loan;
import dev.black.blackthequerest.exception.EntityNotFoundException;
import dev.black.blackthequerest.mapper.BookMapper;
import dev.black.blackthequerest.repository.BookRepository;
import dev.black.blackthequerest.repository.LoanRepository;
import dev.black.blackthequerest.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;
    private final BookMapper bookMapper;

    @Autowired
    public BookServiceImpl(BookRepository bookRepository, LoanRepository loanRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.loanRepository = loanRepository;
        this.bookMapper = bookMapper;
    }

    @Override
    public BookResponseDto createBook(BookCreateRequestDto requestDto) {
        Book book = bookMapper.toEntity(requestDto);
        Book saved = bookRepository.save(book);
        return bookMapper.toResponseDto(saved);
    }

    @Override
    public BookResponseDto updateBook(Long id, BookUpdateRequestDto requestDto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + id));
        bookMapper.updateEntity(book, requestDto);
        Book updated = bookRepository.save(book);
        return bookMapper.toResponseDto(updated);
    }

    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Optional<BookResponseDto> getBookById(Long id) {
        return bookRepository.findById(id).map(bookMapper::toResponseDto);
    }

    @Override
    public Optional<BookResponseDto> getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn).map(bookMapper::toResponseDto);
    }

    @Override
    public Page<BookDto> searchBooks(String title, String author, String genre, Pageable pageable) {
        // Use JPQL-based searchBooks method in repository
        Page<Book> books = bookRepository.searchBooks(
            (title == null || title.isEmpty()) ? null : title,
            (author == null || author.isEmpty()) ? null : author,
            (genre == null || genre.isEmpty()) ? null : genre,
            pageable
        );
        return books.map(bookMapper::toDto);
    }

    @Override
    public boolean isBookAvailable(String isbn) {
        return bookRepository.findByIsbn(isbn)
                .map(book -> loanRepository.countByBookIdAndStatus(book.getId(), Loan.LoanStatus.ON_LOAN) == 0)
                .orElse(false);
    }
}
