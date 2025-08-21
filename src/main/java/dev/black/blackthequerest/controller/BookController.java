package dev.black.blackthequerest.controller;

import dev.black.blackthequerest.dto.BookCreateRequestDto;
import dev.black.blackthequerest.dto.BookDto;
import dev.black.blackthequerest.dto.BookResponseDto;
import dev.black.blackthequerest.dto.BookUpdateRequestDto;
import dev.black.blackthequerest.exception.BookNotAvailableException;
import dev.black.blackthequerest.exception.EntityNotFoundException;
import dev.black.blackthequerest.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(@RequestBody BookCreateRequestDto requestDto) {
        BookResponseDto responseDto = bookService.createBook(requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateBook(@PathVariable Long id, @RequestBody BookUpdateRequestDto requestDto) {
        BookResponseDto responseDto = bookService.updateBook(id, requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id) {
        BookResponseDto responseDto = bookService.getBookById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with id: " + id));
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookResponseDto> getBookByIsbn(@PathVariable String isbn) {
        BookResponseDto responseDto = bookService.getBookByIsbn(isbn)
                .orElseThrow(() -> new EntityNotFoundException("Book not found with ISBN: " + isbn));
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping
    public ResponseEntity<Page<BookDto>> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String genre,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BookDto> dtoPage = bookService.searchBooks(title, author, genre, pageable);
        return ResponseEntity.ok(dtoPage);
    }

    @GetMapping("/available/{isbn}")
    public ResponseEntity<Boolean> isBookAvailable(@PathVariable String isbn) {
        return ResponseEntity.ok(bookService.isBookAvailable(isbn));
    }
}
