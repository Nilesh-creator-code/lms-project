package com.exampleLMS.demo.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exampleLMS.demo.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserId(String userId);
    List<Transaction> findByBookId(String bookId);
    List<Transaction> findByTransactionType(String transactionType);
    List<Transaction> findByStatus(String status);

    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.status = 'ACTIVE'")
    List<Transaction> findActiveTransactionsByUser(String userId);

    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.status = 'OVERDUE'")
    List<Transaction> findOverdueTransactionsByUser(String userId);

    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.transactionType = 'BORROW'")
    List<Transaction> findBorrowedBooksByUser(String userId);

    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.transactionType = 'RESERVE'")
    List<Transaction> findReservedBooksByUser(String userId);

    @Query("SELECT t FROM Transaction t WHERE t.bookId = ?1 AND t.status = 'ACTIVE'")
    List<Transaction> findActiveTransactionsByBook(String bookId);

    @Query("SELECT t FROM Transaction t WHERE t.bookId = ?1 AND t.transactionType = 'BORROW' AND t.status = 'ACTIVE'")
    List<Transaction> findBorrowedCopiesByBook(String bookId);

    @Query("SELECT t FROM Transaction t WHERE t.bookId = ?1 AND t.transactionType = 'RESERVE' AND t.status = 'ACTIVE'")
    List<Transaction> findReservedCopiesByBook(String bookId);

    @Query("SELECT t FROM Transaction t WHERE t.dueDate < ?1 AND t.status = 'ACTIVE'")
    List<Transaction> findOverdueTransactions(LocalDateTime currentDate);

    @Query("SELECT t FROM Transaction t WHERE t.dueDate < ?1 AND t.dueDate > ?2 AND t.status = 'ACTIVE'")
    List<Transaction> findTransactionsDueBetween(LocalDateTime endDate, LocalDateTime startDate);

    @Query("SELECT t FROM Transaction t WHERE t.transactionDate >= ?1 AND t.transactionDate <= ?2")
    List<Transaction> findTransactionsBetween(LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.transactionDate >= ?2 AND t.transactionDate <= ?3")
    List<Transaction> findUserTransactionsBetween(String userId, LocalDateTime startDate, LocalDateTime endDate);

    @Query("SELECT t FROM Transaction t WHERE t.fineAmount > 0")
    List<Transaction> findTransactionsWithFines();

    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.fineAmount > 0")
    List<Transaction> findUserTransactionsWithFines(String userId);

    @Query("SELECT t FROM Transaction t WHERE t.finePaid = false AND t.fineAmount > 0")
    List<Transaction> findUnpaidFines();

    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.finePaid = false AND t.fineAmount > 0")
    List<Transaction> findUserUnpaidFines(String userId);

    @Query("SELECT t FROM Transaction t WHERE t.renewalCount > 0")
    List<Transaction> findRenewedTransactions();

    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.renewalCount > 0")
    List<Transaction> findUserRenewedTransactions(String userId);

    // Statistics queries
    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.transactionType = 'BORROW'")
    long countTotalBorrows();

    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.transactionType = 'RETURN'")
    long countTotalReturns();

    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.transactionType = 'RESERVE'")
    long countTotalReservations();

    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.status = 'OVERDUE'")
    long countOverdueTransactions();

    @Query("SELECT COUNT(t) FROM Transaction t WHERE t.fineAmount > 0")
    long countTransactionsWithFines();

    // Check if user has borrowed a specific book
    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.bookId = ?2 AND t.transactionType = 'BORROW' AND t.status = 'ACTIVE'")
    Optional<Transaction> findActiveBorrowByUserAndBook(String userId, String bookId);

    // Check if user has reserved a specific book
    @Query("SELECT t FROM Transaction t WHERE t.userId = ?1 AND t.bookId = ?2 AND t.transactionType = 'RESERVE' AND t.status = 'ACTIVE'")
    Optional<Transaction> findActiveReservationByUserAndBook(String userId, String bookId);
}
