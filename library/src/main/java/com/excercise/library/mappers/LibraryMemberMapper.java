package com.excercise.library.mappers;
import com.excercise.library.dtos.MemberResponseDto;
import com.excercise.library.entities.LibraryMember;
import com.excercise.library.model.MemberRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface LibraryMemberMapper {

    MemberResponseDto toResponseDto(LibraryMember libraryMember);

    LibraryMember toMember(MemberRequest memberRequest);
}
