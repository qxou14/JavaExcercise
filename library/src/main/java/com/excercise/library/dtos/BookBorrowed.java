package com.excercise.library.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookBorrowed {

    private Long bookId;
    private Long memberId;
    private Long borrowingId;
}
