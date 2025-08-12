package com.example.library.dto;

import com.example.library.entity.Loan;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LoanDTO {
    private Long id;
    private Long userId;
    private Long bookId;
    private LocalDate loanDate;
    private Long daysBorrowed;

    public LoanDTO(Loan loan) {
        this.id = loan.getId();
        this.userId = loan.getUser().getId();
        this.bookId = loan.getBook().getId();
        this.loanDate = loan.getLoanDate();
        this.daysBorrowed = ChronoUnit.DAYS.between(loan.getLoanDate(), LocalDate.now());
    }

}
