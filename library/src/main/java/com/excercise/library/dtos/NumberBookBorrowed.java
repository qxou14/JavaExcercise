package com.excercise.library.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NumberBookBorrowed {
    private Long bookId;
    private String bookTitle;
    private Long totalBorrowings;
}
