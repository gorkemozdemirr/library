package com.example.library.controller;

import com.example.library.dto.LoanDTO;
import com.example.library.entity.Loan;
import com.example.library.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/borrow")
    public Loan borrowBook(@RequestParam Long userId, @RequestParam Long bookId) {
        return loanService.borrowBook(userId, bookId);
    }

    @PostMapping("/return")
    public Loan returnBook(@RequestParam Long loanId) {
        return loanService.returnBook(loanId);
    }

    @GetMapping
    public List<Loan> getAllLoans() {return loanService.getAllLoans();
    }

    @GetMapping("/borrowed")
    public List<Loan> getBorrowedBooks() {
        return loanService.getBorrowedBooks();
    }

    @GetMapping("/overdue")
    public List<LoanDTO> getOverdueBooks() {
        return loanService.getOverdueBooks();
    }


}
