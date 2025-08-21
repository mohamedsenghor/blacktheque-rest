package dev.black.blackthequerest.repository;


import dev.black.blackthequerest.entity.Loan;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    long countByBookIdAndStatus(Long book_id, Loan.LoanStatus status);

    @Query("""
        SELECT l FROM Loan l
        WHERE (:bookId IS NULL OR l.book.id = :bookId)
          AND (:userId IS NULL OR l.user.id = :userId)
          AND (:status IS NULL OR l.status = :status)
          AND (:loanDateStart IS NULL OR l.loanDate >= :loanDateStart)
          AND (:loanDateEnd IS NULL OR l.loanDate <= :loanDateEnd)
          AND (:dueDateStart IS NULL OR l.dueDate >= :dueDateStart)
          AND (:dueDateEnd IS NULL OR l.dueDate <= :dueDateEnd)
          AND (:returnDateStart IS NULL OR l.returnDate >= :returnDateStart)
          AND (:returnDateEnd IS NULL OR l.returnDate <= :returnDateEnd)
    """)
    Page<Loan> searchLoans(
        @Param("bookId") Long bookId,
        @Param("userId") Long userId,
        @Param("status") String status,
        @Param("loanDateStart") LocalDate loanDateStart,
        @Param("loanDateEnd") LocalDate loanDateEnd,
        @Param("dueDateStart") LocalDate dueDateStart,
        @Param("dueDateEnd") LocalDate dueDateEnd,
        @Param("returnDateStart") LocalDate returnDateStart,
        @Param("returnDateEnd") LocalDate returnDateEnd,
        Pageable pageable
    );
}
