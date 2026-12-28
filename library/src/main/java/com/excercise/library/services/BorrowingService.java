package com.excercise.library.services;

import com.excercise.library.dtos.BorrowBookRequest;
import com.excercise.library.dtos.BorrowerDetail;
import com.excercise.library.entities.Book;
import com.excercise.library.entities.Borrowing;
import com.excercise.library.entities.BorrowingAudit;
import com.excercise.library.entities.LibraryMember;
import com.excercise.library.mappers.BorrowingMapper;
import com.excercise.library.repositories.BookRepository;
import com.excercise.library.repositories.BorrowingAuditRepository;
import com.excercise.library.repositories.BorrowingRepository;
import com.excercise.library.repositories.LibraryMemberRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class BorrowingService {
    private final BorrowingRepository borrowingRepository;
    private final BorrowingMapper borrowingMapper;
    private final LibraryMemberRepository libraryMemberRepository;
    private final BookRepository bookRepository;
    private final BorrowingAuditRepository borrowingAuditRepository;

    public BorrowerDetail findBorrowDetail(Long borrowingId) {
        Borrowing borrowing = borrowingRepository.findById(borrowingId).orElse(null);
        return borrowingMapper.toBorrowDetail(borrowing);
    }

    @Transactional
    public void borrowBook(BorrowBookRequest borrowBookRequest) {
        //1.  Find the member.
        LibraryMember libraryMember = libraryMemberRepository.findById(borrowBookRequest.getMemberId()).orElseThrow();
        //2.  Find the book.
        Book book = bookRepository.findById(borrowBookRequest.getBookId()).orElseThrow();
        //3.  Check whether the book is available.

        if(!book.isAvailable()){
            throw new RuntimeException("Book is unavailable");
        }


        Borrowing borrowing = Borrowing.builder()
                .borrowDate(LocalDate.now())
                .createdAt(LocalDateTime.now())
                .dueDate(LocalDate.now().plusDays(7))
                .returnDate(null)
                .libraryMember(libraryMember)
                .book(book)
                .borrowingAudits(new ArrayList<>())
                .status("BORROWED")
                .build();

        // excercise 8a which handles audit
        //borrowingAudit is not owned by Borrowing, so we need to save in the borrowingAudit table not here
        BorrowingAudit borrowingAudit = BorrowingAudit.builder()
                .action("BORROWED")
                .actionDate(LocalDateTime.now())
                .description("SOME TEST")
                .borrowing(borrowing)
                .build();


        //4.  Create a borrowing record.
        // Book do not own borrowing , so we can't do below alone
        book.getBorrowings().add(borrowing);
        //need to do this as well
        borrowingRepository.save(borrowing);
        

        borrowing.getBorrowingAudits().add(borrowingAudit);
        borrowingAuditRepository.save(borrowingAudit);
        // end of auditing



        //5.  Mark the book as unavailable.
        book.setAvailable(false);

    }

    @Transactional
    public void returnBook(Long borrowingId) {
        // Find borrowing record
        Borrowing borrowingRecord = borrowingRepository.findById(borrowingId).orElseThrow();
        // Update return date
        borrowingRecord.setReturnDate(LocalDate.now());
        //Change status to return
        borrowingRecord.setStatus("RETURNED");

        //Mark book as  available
        //this is owning side, so we can do it
        borrowingRecord.getBook().setAvailable(true);

    }
}
