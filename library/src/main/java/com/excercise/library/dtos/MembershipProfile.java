package com.excercise.library.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MembershipProfile {
    private String membershipNumber;
    private String membershipType;
    private LocalDate expirationDate;
}
