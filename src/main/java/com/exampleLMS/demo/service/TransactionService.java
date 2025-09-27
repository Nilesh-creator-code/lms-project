package com.exampleLMS.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.exampleLMS.demo.model.Book;
import com.exampleLMS.demo.model.Transaction;
import com.exampleLMS.demo.model.User;
import com.exampleLMS.demo.repository.BookRepository;
import com.exampleLMS.demo.repository.TransactionRepository;
import com.exampleLMS.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionService {
    
    private final TransactionRepository transactionRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final UserService userService;
    private final BookService bookService;
    
    // Borrowing period constants (in days)
    private static final int STUDENT_BORROW_DAYS = 14;
    private static final int TEACHER_BORROW_DAYS = 30;
    private static final double DAILY_FINE_RATE = 0.50; // $0.50 per day
    
    public Transaction borrowBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // Check if user can borrow more books
        if (!userService.canBorrowMoreBooks(userId)) {
            throw new RuntimeException("User has reached maximum borrowing limit");
        }

        // Check if book is available
        if (!book.isAvailable()) {
            throw new RuntimeException("Book is not available for borrowing");
        }

        // Check if user already has this book borrowed
        Optional<Transaction> existingBorrow = transactionRepository
                .findActiveBorrowByUserAndBook(userId.toString(), bookId.toString());
        if (existingBorrow.isPresent()) {
            throw new RuntimeException("User already has this book borrowed");
        }

        // Check if user has overdue books
        if (user.isHasOverdueBooks()) {
            throw new RuntimeException("User has overdue books and cannot borrow new ones");
        }

        // Check if user has unpaid fines
        if (user.getTotalFines() > 0) {
            throw new RuntimeException("User has unpaid fines and cannot borrow books");
        }

        // Check if user can access this book
        if (!bookService.canUserAccessBook(bookId, user.getRole())) {
            throw new RuntimeException("User does not have permission to borrow this book");
        }

        // Create transaction
        Transaction transaction = new Transaction();
        transaction.setUserId(userId.toString());
        transaction.setBookId(bookId.toString());
        transaction.setTransactionType("BORROW");
        transaction.setTransactionDate(LocalDateTime.now());

        // Set due date based on user role
        int borrowDays = user.isTeacher() ? TEACHER_BORROW_DAYS : STUDENT_BORROW_DAYS;
        transaction.setDueDate(LocalDateTime.now().plusDays(borrowDays));

        transaction.setStatus("ACTIVE");
        transaction.setBookTitle(book.getTitle());
        transaction.setBookIsbn(book.getIsbn());
        transaction.setUserName(user.getFullName());
        transaction.setUserRole(user.getRole());

        // Update book availability
        bookService.updateBookAvailability(bookId, -1);
        bookService.incrementBookBorrows(bookId);

        // Update user's borrowed books count
        userService.updateBorrowedBooksCount(userId, 1);

        return transactionRepository.save(transaction);
    }
    
    public Transaction returnBook(Long userId, Long bookId) {
        Transaction transaction = transactionRepository
                .findActiveBorrowByUserAndBook(userId.toString(), bookId.toString())
                .orElseThrow(() -> new RuntimeException("No active borrow found for this book"));

        // Calculate fines if overdue
        if (transaction.isOverdue()) {
            transaction.calculateFine(DAILY_FINE_RATE);
            userService.updateUserFines(userId, transaction.getFineAmount());
        }

        // Mark transaction as completed
        transaction.markAsReturned();

        // Update book availability
        bookService.updateBookAvailability(bookId, 1);

        // Update user's borrowed books count
        userService.updateBorrowedBooksCount(userId, -1);

        return transactionRepository.save(transaction);
    }
    
    public Transaction renewBook(Long userId, Long bookId) {
        Transaction transaction = transactionRepository
                .findActiveBorrowByUserAndBook(userId.toString(), bookId.toString())
                .orElseThrow(() -> new RuntimeException("No active borrow found for this book"));

        if (!transaction.canBeRenewed()) {
            throw new RuntimeException("Book cannot be renewed");
        }

        // Check if book is reserved by another user
        List<Transaction> reservations = transactionRepository
                .findReservedCopiesByBook(bookId.toString());
        if (!reservations.isEmpty()) {
            throw new RuntimeException("Book is reserved by another user and cannot be renewed");
        }

        // Extend due date
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        int renewDays = user.isTeacher() ? TEACHER_BORROW_DAYS : STUDENT_BORROW_DAYS;
        transaction.setDueDate(LocalDateTime.now().plusDays(renewDays));
        transaction.incrementRenewalCount();

        return transactionRepository.save(transaction);
    }
    
    public Transaction reserveBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // Check if user already has this book reserved
        Optional<Transaction> existingReservation = transactionRepository
                .findActiveReservationByUserAndBook(userId.toString(), bookId.toString());
        if (existingReservation.isPresent()) {
            throw new RuntimeException("User already has this book reserved");
        }

        // Check if user already has this book borrowed
        Optional<Transaction> existingBorrow = transactionRepository
                .findActiveBorrowByUserAndBook(userId.toString(), bookId.toString());
        if (existingBorrow.isPresent()) {
            throw new RuntimeException("User already has this book borrowed");
        }

        // Check if book can be reserved
        if (!book.canBeReserved()) {
            throw new RuntimeException("Book cannot be reserved");
        }

        // Create reservation transaction
        Transaction transaction = new Transaction();
        transaction.setUserId(userId.toString());
        transaction.setBookId(bookId.toString());
        transaction.setTransactionType("RESERVE");
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setStatus("ACTIVE");
        transaction.setBookTitle(book.getTitle());
        transaction.setBookIsbn(book.getIsbn());
        transaction.setUserName(user.getFullName());
        transaction.setUserRole(user.getRole());

        // Update book reservation count
        bookService.incrementBookReservations(bookId);

        return transactionRepository.save(transaction);
    }

    public void cancelReservation(Long userId, Long bookId) {
        Transaction transaction = transactionRepository
                .findActiveReservationByUserAndBook(userId.toString(), bookId.toString())
                .orElseThrow(() -> new RuntimeException("No active reservation found for this book"));

        transaction.setStatus("CANCELLED");
        transactionRepository.save(transaction);
    }
    
    public List<Transaction> getUserTransactions(String userId) {
        return transactionRepository.findByUserId(userId);
    }
    
    public List<Transaction> getUserActiveTransactions(String userId) {
        return transactionRepository.findActiveTransactionsByUser(userId);
    }
    
    public List<Transaction> getUserOverdueTransactions(String userId) {
        return transactionRepository.findOverdueTransactionsByUser(userId);
    }
    
    public List<Transaction> getUserBorrowedBooks(String userId) {
        return transactionRepository.findBorrowedBooksByUser(userId);
    }
    
    public List<Transaction> getUserReservedBooks(String userId) {
        return transactionRepository.findReservedBooksByUser(userId);
    }
    
    public List<Transaction> getBookTransactions(String bookId) {
        return transactionRepository.findByBookId(bookId);
    }
    
    public List<Transaction> getOverdueTransactions() {
        return transactionRepository.findOverdueTransactions(LocalDateTime.now());
    }
    
    public List<Transaction> getTransactionsWithFines() {
        return transactionRepository.findTransactionsWithFines();
    }
    
    public List<Transaction> getUserTransactionsWithFines(String userId) {
        return transactionRepository.findUserTransactionsWithFines(userId);
    }
    
    public List<Transaction> getUnpaidFines() {
        return transactionRepository.findUnpaidFines();
    }
    
    public List<Transaction> getUserUnpaidFines(String userId) {
        return transactionRepository.findUserUnpaidFines(userId);
    }
    
    public void payFine(Long transactionId, double amount) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (transaction.getFineAmount() < amount) {
            throw new RuntimeException("Payment amount exceeds fine amount");
        }

        transaction.setFinePaid(true);
        transaction.setFinePaidDate(LocalDateTime.now());

        // Update user's total fines
        userService.payFines(Long.parseLong(transaction.getUserId()), amount);

        transactionRepository.save(transaction);
    }

    public void processOverdueBooks() {
        List<Transaction> overdueTransactions = getOverdueTransactions();

        for (Transaction transaction : overdueTransactions) {
            transaction.markAsOverdue();
            transactionRepository.save(transaction);

            // Update user's overdue status
            User user = userRepository.findById(Long.parseLong(transaction.getUserId()))
                    .orElseThrow(() -> new RuntimeException("User not found"));
            user.setHasOverdueBooks(true);
            userRepository.save(user);
        }
    }
    
    public void processReservations() {
        // This method would be called when a book becomes available
        // to notify users who have reserved it
        // Implementation would depend on notification system
    }
    
    // Statistics methods
    public long getTotalBorrows() {
        return transactionRepository.countTotalBorrows();
    }
    
    public long getTotalReturns() {
        return transactionRepository.countTotalReturns();
    }
    
    public long getTotalReservations() {
        return transactionRepository.countTotalReservations();
    }
    
    public long getOverdueTransactionsCount() {
        return transactionRepository.countOverdueTransactions();
    }
    
    public long getTransactionsWithFinesCount() {
        return transactionRepository.countTransactionsWithFines();
    }
} 