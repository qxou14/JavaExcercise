package com.excercise.library.dtos;

import lombok.Data;

@Data
public class BorrowBookRequest {
    private Long bookId;
    private Long memberId;
}
