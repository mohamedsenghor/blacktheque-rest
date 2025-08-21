package dev.black.blackthequerest.mapper;

import dev.black.blackthequerest.dto.BookCreateRequestDto;
import dev.black.blackthequerest.dto.BookDto;
import dev.black.blackthequerest.dto.BookResponseDto;
import dev.black.blackthequerest.dto.BookUpdateRequestDto;
import dev.black.blackthequerest.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    public BookDto toDto(Book book) {
        if (book == null) return null;
        BookDto dto = new BookDto();
        dto.setId(book.getId());
        dto.setIsbn(book.getIsbn());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setGenre(book.getGenre());
        dto.setPublicationYear(book.getPublicationYear());
        dto.setPrice(book.getPrice());
        return dto;
    }

    public Book toEntity(BookCreateRequestDto dto) {
        if (dto == null) return null;
        Book book = new Book();
        book.setIsbn(dto.getIsbn());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setGenre(dto.getGenre());
        book.setPublicationYear(dto.getPublicationYear());
        book.setPrice(dto.getPrice());
        return book;
    }

    public void updateEntity(Book book, BookUpdateRequestDto dto) {
        if (book == null || dto == null) return;
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setGenre(dto.getGenre());
        book.setPublicationYear(dto.getPublicationYear());
        book.setPrice(dto.getPrice());
    }

    public BookResponseDto toResponseDto(Book book) {
        if (book == null) return null;
        BookResponseDto dto = new BookResponseDto();
        dto.setId(book.getId());
        dto.setIsbn(book.getIsbn());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setGenre(book.getGenre());
        dto.setPublicationYear(book.getPublicationYear());
        dto.setPrice(book.getPrice());
        return dto;
    }

    public Book fromResponseToEntity(BookResponseDto bookResponseDto) {
        if (bookResponseDto == null) return null;
        Book book = new Book();
        book.setId(bookResponseDto.getId());
        book.setIsbn(bookResponseDto.getIsbn());
        book.setTitle(bookResponseDto.getTitle());
        book.setAuthor(bookResponseDto.getAuthor());
        book.setGenre(bookResponseDto.getGenre());
        book.setPublicationYear(bookResponseDto.getPublicationYear());
        book.setPrice(bookResponseDto.getPrice());
        return book;
    }
}
