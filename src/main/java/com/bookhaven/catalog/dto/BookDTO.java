package com.bookhaven.catalog.dto;

import java.util.List;

public record BookDTO(
        Long id,
        String isbn,
        String title,
        String author,
        int year,
        List<CopyDTO> copies
) {
}
