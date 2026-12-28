package com.excercise.library.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "library_member")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class LibraryMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name ="last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    //2026-12-26
    @Column(name = "membership_date", nullable = false)
    private LocalDate membershipDate;

    //2026-12-26T10:30:45
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @OneToOne(mappedBy = "libraryMember")
    private MembershipProfile membershipProfile;

    //one person can have many borrowing history
    @OneToMany(mappedBy = "libraryMember")
    private List<Borrowing> borrowings = new ArrayList<>();
}
