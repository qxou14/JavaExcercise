package com.excercise.library.controllers;

import com.excercise.library.dtos.BorrowBookRequest;
import com.excercise.library.dtos.BorrowerDetail;
import com.excercise.library.mappers.BorrowingMapper;
import com.excercise.library.repositories.BorrowingRepository;
import com.excercise.library.services.BorrowingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrowings")
@RequiredArgsConstructor
public class BorrowingController {

    private final BorrowingService borrowingService;

    @GetMapping("/{borrowingId}")
    public ResponseEntity<BorrowerDetail> findBorrowDetail(@PathVariable Long borrowingId){
        return ResponseEntity.ok(borrowingService.findBorrowDetail(borrowingId));
    }

    @PostMapping
    public void borrowBook( @RequestBody BorrowBookRequest borrowBookRequest){
        borrowingService.borrowBook(borrowBookRequest);
    }

    @PutMapping("/{borrowingId}/return")
    public void returnBook(@PathVariable Long borrowingId){
        borrowingService.returnBook(borrowingId);
    }
}
