package com.excercise.library.repositories;

import com.excercise.library.entities.LibraryMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryMemberRepository extends JpaRepository<LibraryMember,Long> {

    boolean existsByEmail(String email);
}
