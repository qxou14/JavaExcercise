package com.excercise.library.dtos;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MembershipUserInfo{
    private Long id;
    private String firstName;
    private String lastName;
    private MembershipProfile membershipProfile;
}
