package com.example.library.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "loans")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // İlişkili kullanıcı
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // İlişkili kitap
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    // Ödünç alma tarihi
    @Column(name = "loan_date")
    private LocalDate loanDate;

    // Geri getirme tarihi (null ise hala ödünçte demektir)
    @Column(name = "return_date")
    private LocalDate returnDate;
}
