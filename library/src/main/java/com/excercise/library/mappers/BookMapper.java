package com.excercise.library.mappers;

import com.excercise.library.dtos.AuthorDto;
import com.excercise.library.dtos.BookDetails;
import com.excercise.library.dtos.BookResponseDto;
import com.excercise.library.entities.Author;
import com.excercise.library.entities.Book;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookResponseDto toDto(Book book);

    AuthorDto toAuthorDto(Author author);

    BookDetails toBookDetail(Book book);
}
