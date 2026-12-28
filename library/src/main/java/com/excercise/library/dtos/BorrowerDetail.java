package com.excercise.library.dtos;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class BorrowerDetail {

    private Long id;
    private String bookTitle;
    private LocalDate borrowDate;
    private UserInfo member;
}
