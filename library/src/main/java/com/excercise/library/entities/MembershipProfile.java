package com.excercise.library.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Table(name = "membership_profile")
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MembershipProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "membership_number", nullable = false, unique = true, length = 50)
    private String membershipNumber;

    @Column(name = "membership_type", nullable = false, length = 50)
    private String membershipType;

    @Column(name = "expiration_date", nullable = false)
    private LocalDate expirationDate;

    /*
    *
    *
    *  CONSTRAINT fk_profile_member
        FOREIGN KEY (member_id)
        REFERENCES library_member(id)
        ON DELETE CASCADE
        *
    * */
    @OneToOne
    @JoinColumn(name = "member_id", nullable = false, unique = true) //this is owning side
    private LibraryMember libraryMember;

}
