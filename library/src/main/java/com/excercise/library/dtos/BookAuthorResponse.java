package com.excercise.library.dtos;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class BookAuthorResponse {

    private Long id;
    private String title;
    private List<AuthorDto> authors;
}
