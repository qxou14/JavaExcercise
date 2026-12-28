package com.excercise.library.controllers;

import com.excercise.library.dtos.BookDetails;
import com.excercise.library.dtos.BorrowingDetailDto;
import com.excercise.library.dtos.MemberResponseDto;
import com.excercise.library.dtos.MembershipUserInfo;
import com.excercise.library.model.MemberRequest;
import com.excercise.library.services.LibraryMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class LibraryMemberController {

    private final LibraryMemberService libraryMemberService;

    @GetMapping
    public ResponseEntity<List<MemberResponseDto>> getAllMembers(){
        List<MemberResponseDto> response = libraryMemberService.getAllMembers();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<MemberResponseDto> registerMember(@Valid @RequestBody MemberRequest memberRequest){
        MemberResponseDto response = libraryMemberService.registerUser(memberRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponseDto> findMember(@PathVariable Long id){
        return ResponseEntity.ok(libraryMemberService.findMember(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberResponseDto> updateMember(@PathVariable Long id,
                                                        @Valid @RequestBody MemberRequest request){
        return ResponseEntity.ok(libraryMemberService.updateMember(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id) {
        libraryMemberService.deleteMemberById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{memberId}/borrowing")
    public ResponseEntity<BorrowingDetailDto> findBorrowingDetail(@PathVariable Long memberId){
        BorrowingDetailDto response = libraryMemberService.findBorrowingDetail(memberId);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/{memberId}/membership-profile")
    public ResponseEntity<MembershipUserInfo> findMembershipProfile(@PathVariable Long memberId){
        MembershipUserInfo response = libraryMemberService.findMembershipProfile(memberId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{memberId}/borrowed-books")
    public ResponseEntity<List<BookDetails>> findBooksBorrowedByMember(@PathVariable Long memberId){
        List<BookDetails> response = libraryMemberService.findBooksBorrowedByMember(memberId);
        return ResponseEntity.ok(response);
    }


}
