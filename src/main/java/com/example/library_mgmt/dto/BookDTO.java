package com.example.library_mgmt.dto;

import java.time.LocalDate;
import java.util.List;

public class BookDTO {

    private String title;
    private String genre;
    private Double price;
    private LocalDate publishedDate;
    private String language;
    private Boolean available;
    private List<String> formats;
    private Long authorId;

    // getters and setters
}