package com.excercise.library.services;

import com.excercise.library.dtos.AuthorDto;
import com.excercise.library.dtos.BookAuthorResponse;
import com.excercise.library.dtos.BookResponseDto;
import com.excercise.library.dtos.NumberBookBorrowed;
import com.excercise.library.entities.Book;
import com.excercise.library.mappers.BookMapper;
import com.excercise.library.repositories.BookRepository;
import com.excercise.library.repositories.BorrowingRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookMapper bookMapper;
    private final BookRepository bookRepository;
    private final BorrowingRepository borrowingRepository;

    public Page<BookResponseDto> getAllBooks(int page, int size, String sortBy, String direction,String title){
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.Direction.fromString(direction),
                sortBy
        );

        if(title == null || title.isBlank()){
            return bookRepository.findAll(pageable)
                    .map(bookMapper::toDto);
        }
        return bookRepository.findByTitleContainingIgnoreCase(title.trim(),pageable)
                .map(bookMapper::toDto);
    }

    public BookAuthorResponse getBookAuthor(Long bookId) {
        Book book = bookRepository.findById(bookId).orElse(null);
        List<AuthorDto> authorList = book.getAuthors().stream()
                .map(bookMapper::toAuthorDto)
                .toList();

        BookAuthorResponse bookAuthorResponse = BookAuthorResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .authors(authorList)
                .build();
        return bookAuthorResponse;

    }

    public List<NumberBookBorrowed> findMostBorrowedBooks() {
        return borrowingRepository.findMostBorrowedBooks();
    }
}
