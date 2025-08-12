package com.example.library.repository;

import com.example.library.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    // Henüz geri verilmemiş (aktif) ödünç kaydı olup olmadığını kontrol etmek için
    Optional<Loan> findByBookIdAndReturnDateIsNull(Long bookId);

    List<Loan> findByReturnDateIsNull();

}


