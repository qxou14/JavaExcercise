package com.excercise.library.repositories;

import com.excercise.library.dtos.BookBorrowed;
import com.excercise.library.dtos.NumberBookBorrowed;
import com.excercise.library.entities.Book;
import com.excercise.library.entities.Borrowing;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BorrowingRepository extends JpaRepository<Borrowing,Long> {


    // cause n+1 problem
//    @Query("""
//    SELECT new com.excercise.library.dtos.BookBorrowed(
//        borrowing.book.id,
//        borrowing.libraryMember.id,
//        borrowing.id
//    )
//    FROM Borrowing borrowing
//    WHERE borrowing.libraryMember.id = :memberId
//""")
//    List<BookBorrowed> findBookBorrowedByMember(
//            @Param("memberId") Long memberId
//    );

    //two ways to solve it
    // join them
    //You explicitly tell Hibernate through JPQL to join and fetch a relationship.
//    @Query("""
//    SELECT b
//    FROM Borrowing br
//    JOIN FETCH br.book b
//    WHERE br.libraryMember.id = :memberId
//    """)
//    List<Book> findBooksByMemberId(@Param("memberId") Long memberId);

    //use entity graph
    //You tell Hibernate which relationships to fetch eagerly for that particular query. Hibernate decides how to execute that fetching plan.
    @EntityGraph(attributePaths = {"book"})
    @Query("""
    SELECT br.book
    FROM Borrowing br
    WHERE br.libraryMember.id = :memberId
    """)
    List<Book> findBooksByMemberId(@Param("memberId") Long memberId);



    @Query("""
    SELECT new com.excercise.library.dtos.NumberBookBorrowed(
        b.id,
        b.title,
        COUNT(b.id)
    )
    FROM Borrowing br
    JOIN br.book b
    GROUP BY b.id, b.title
    ORDER BY COUNT(b.id) DESC
    """)
    List<NumberBookBorrowed> findMostBorrowedBooks();
}
