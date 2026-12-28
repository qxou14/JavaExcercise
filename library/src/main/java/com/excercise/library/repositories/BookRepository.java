package com.excercise.library.repositories;

import com.excercise.library.entities.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {

    Page<Book> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
