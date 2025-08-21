package dev.black.blackthequerest.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BookCreateRequestDto {
    private String isbn;
    private String title;
    private String author;
    private String genre;
    private Integer publicationYear;
    private BigDecimal price;
}
