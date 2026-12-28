package com.excercise.library.controllers;

import com.excercise.library.dtos.BookAuthorResponse;
import com.excercise.library.dtos.BookResponseDto;
import com.excercise.library.dtos.NumberBookBorrowed;
import com.excercise.library.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<Page<BookResponseDto>> getAllBooks(@RequestParam(defaultValue = "0") int page,
                                                             @RequestParam(defaultValue = "10") int size,
                                                             @RequestParam(defaultValue = "title") String sortBy,
                                                             @RequestParam(defaultValue = "asc") String direction,
                                                             @RequestParam(required = false) String title){
        return ResponseEntity.ok(bookService.getAllBooks(page,size,sortBy,direction,title));
    }

    @GetMapping("/{bookId}/authors")
    public ResponseEntity<BookAuthorResponse> getBookAuthor(@PathVariable Long bookId){
        return ResponseEntity.ok(bookService.getBookAuthor(bookId));
    }

    @GetMapping("/most-borrowed")
    public ResponseEntity<List<NumberBookBorrowed>> findMostBorrowedBooks(){
        return ResponseEntity.ok(bookService.findMostBorrowedBooks());
    }
}
