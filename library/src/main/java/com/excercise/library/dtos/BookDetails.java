package com.excercise.library.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookDetails {

    private Long id;
    private String title;
    private String isbn;
}
