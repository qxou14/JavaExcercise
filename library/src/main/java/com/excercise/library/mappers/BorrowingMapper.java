package com.excercise.library.mappers;

import com.excercise.library.dtos.BorrowerDetail;
import com.excercise.library.entities.Borrowing;
import com.excercise.library.model.BorrowingInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BorrowingMapper {

    @Mapping(source = "id" , target = "borrowingId")
    @Mapping(source = "book.id" , target = "bookId")
    @Mapping(source = "book.title", target = "bookTitle")
    BorrowingInfo toBorrowInfo(Borrowing borrowing);


    @Mapping(source = "book.title", target = "bookTitle")
    @Mapping(source = "libraryMember.id", target = "member.id")
    @Mapping(source = "libraryMember.firstName", target = "member.firstName")
    @Mapping(source = "libraryMember.lastName", target = "member.lastName")
    BorrowerDetail toBorrowDetail(Borrowing borrowing);
}
