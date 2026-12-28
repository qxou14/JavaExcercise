package com.excercise.library.dtos;

import com.excercise.library.model.BorrowingInfo;
import lombok.*;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class BorrowingDetailDto {

    private Long id;
    private String firstName;
    private String lastName;
    private List<BorrowingInfo> borrowings;
}
