package com.excercise.library.repositories;

import com.excercise.library.entities.MembershipProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MembershipProfileRepository extends JpaRepository<MembershipProfile,Long> {
}
