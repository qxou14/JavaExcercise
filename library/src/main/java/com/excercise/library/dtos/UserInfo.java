package com.excercise.library.dtos;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
public class UserInfo {
    private Long id;
    private String firstName;
    private String lastName;
}
