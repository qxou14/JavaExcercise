package com.excercise.library.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BorrowingInfo {

    private Long borrowingId;
    private Long bookId;
    private String bookTitle;
    private LocalDate borrowDate;
    private LocalDate dueDate;
}
