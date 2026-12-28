package com.excercise.library.services;

import com.excercise.library.dtos.*;
import com.excercise.library.entities.Book;
import com.excercise.library.entities.LibraryMember;
import com.excercise.library.mappers.BookMapper;
import com.excercise.library.mappers.BorrowingMapper;
import com.excercise.library.mappers.LibraryMemberMapper;
import com.excercise.library.model.BorrowingInfo;
import com.excercise.library.model.MemberRequest;
import com.excercise.library.repositories.BookRepository;
import com.excercise.library.repositories.BorrowingRepository;
import com.excercise.library.repositories.LibraryMemberRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryMemberService {

    private final LibraryMemberRepository libraryMemberRepository;
    private final LibraryMemberMapper libraryMemberMapper;
    private final BorrowingMapper borrowingMapper;
    private final BorrowingRepository borrowingRepository;
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public List<MemberResponseDto> getAllMembers(){
        List<MemberResponseDto> libraryMembers = libraryMemberRepository.findAll()
                .stream()
                .map(libraryMemberMapper::toResponseDto)
                .toList();
        return libraryMembers;
    }

    //treat all exception as runtime to reduce time
    public MemberResponseDto registerUser(MemberRequest memberRequest) {
        if(libraryMemberRepository.existsByEmail(memberRequest.getEmail())) {
            throw new RuntimeException(
                    "A member with this email already exists"
            );
        }
        LibraryMember member = libraryMemberMapper.toMember(memberRequest);
        member.setCreatedAt(LocalDateTime.now());
        LibraryMember savedMember = libraryMemberRepository.save(member);
        MemberResponseDto response = MemberResponseDto.builder()
                .id(savedMember.getId())
                .firstName(savedMember.getFirstName())
                .lastName(savedMember.getLastName())
                .email(savedMember.getEmail())
                .membershipDate(savedMember.getMembershipDate())
                .build();
        return response;
    }

    //treat all exception as runtime to reduce time
    public MemberResponseDto findMember(Long id) {
        LibraryMember libraryMember = libraryMemberRepository.findById(id).orElseThrow(() -> new RuntimeException("Cannot find id"));
        return libraryMemberMapper.toResponseDto(libraryMember);
    }

    @Transactional
    public MemberResponseDto updateMember(Long id,MemberRequest memberRequest) {
        LibraryMember libraryMember = libraryMemberRepository.findById(id).orElseThrow(() -> new RuntimeException("Cannot find id"));
        libraryMember.setFirstName(memberRequest.getFirstName());
        libraryMember.setLastName(memberRequest.getLastName());
        libraryMember.setEmail(memberRequest.getEmail());
        libraryMember.setMembershipDate(memberRequest.getMembershipDate());
        return libraryMemberMapper.toResponseDto(libraryMember);
    }


    public void deleteMemberById(Long id) {
        LibraryMember libraryMember = libraryMemberRepository.findById(id).orElseThrow(() -> new RuntimeException("Cannot find id"));
        libraryMemberRepository.delete(libraryMember);
    }

    public BorrowingDetailDto findBorrowingDetail(Long memberId){
        LibraryMember libraryMember = libraryMemberRepository.findById(memberId).orElseThrow(() -> new RuntimeException("Cannot find id"));
        BorrowingDetailDto borrowingDetail = new BorrowingDetailDto();
        borrowingDetail.setId(libraryMember.getId());
        borrowingDetail.setFirstName(libraryMember.getFirstName());
        borrowingDetail.setLastName(libraryMember.getLastName());

        List<BorrowingInfo> borrowingList = libraryMember.getBorrowings()
                .stream()
                .map(borrowingMapper::toBorrowInfo)
                .toList();
        borrowingDetail.setBorrowings(borrowingList);
        return borrowingDetail;

    }

    public MembershipUserInfo findMembershipProfile(Long memberId) {
        LibraryMember libraryMember = libraryMemberRepository.findById(memberId).orElse(null);
        MembershipProfile membershipProfile = new MembershipProfile();
        assert libraryMember != null;
        membershipProfile.setMembershipType(libraryMember.getMembershipProfile().getMembershipType());
        membershipProfile.setMembershipNumber(libraryMember.getMembershipProfile().getMembershipNumber());
        membershipProfile.setExpirationDate(libraryMember.getMembershipProfile().getExpirationDate());

        return MembershipUserInfo.builder()
                .firstName(libraryMember.getFirstName())
                .lastName(libraryMember.getLastName())
                .id(libraryMember.getId())
                .membershipProfile(membershipProfile)
                .build();
    }

//Below causes N+1 problem
//    public List<BookDetails> findBooksBorrowedByMember(Long memberId) {
//        //now we have all the books borrowed by this user
//        List<BookBorrowed> bookBorrowedList = borrowingRepository.findBookBorrowedByMember(memberId);
//        this is where N+1 problem appears
//        List<Book> books = bookBorrowedList.stream()
//                .map(b -> bookRepository.findById(b.getBookId()).orElseThrow())
//                .toList();
//
//        List<BookDetails> bookDetailsList = books.stream()
//                .map(bookMapper::toBookDetail)
//                .toList();
//        return bookDetailsList;
//    }
public List<BookDetails> findBooksBorrowedByMember(Long memberId) {

    // Now we have all the books borrowed by this user
    List<Book> books = borrowingRepository.findBooksByMemberId(memberId);

    List<BookDetails> bookDetailsList = books.stream()
            .map(bookMapper::toBookDetail)
            .toList();

    return bookDetailsList;
}

}
