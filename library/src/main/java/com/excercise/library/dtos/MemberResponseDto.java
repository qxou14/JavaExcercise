package com.excercise.library.dtos;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class MemberResponseDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate membershipDate;
}
