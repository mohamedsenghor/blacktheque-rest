package dev.black.blackthequerest.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BookResponseDto {
    private Long id;
    private String isbn;
    private String title;
    private String author;
    private String genre;
    private Integer publicationYear;
    private BigDecimal price;
}
