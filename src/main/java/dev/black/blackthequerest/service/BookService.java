package dev.black.blackthequerest.service;

import dev.black.blackthequerest.dto.BookCreateRequestDto;
import dev.black.blackthequerest.dto.BookDto;
import dev.black.blackthequerest.dto.BookResponseDto;
import dev.black.blackthequerest.dto.BookUpdateRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface BookService {
    BookResponseDto createBook(BookCreateRequestDto requestDto);
    BookResponseDto updateBook(Long id, BookUpdateRequestDto requestDto);
    void deleteBook(Long id);
    Optional<BookResponseDto> getBookById(Long id);
    Optional<BookResponseDto> getBookByIsbn(String isbn);
    Page<BookDto> searchBooks(String title, String author, String genre, Pageable pageable);
    boolean isBookAvailable(String isbn);
}
