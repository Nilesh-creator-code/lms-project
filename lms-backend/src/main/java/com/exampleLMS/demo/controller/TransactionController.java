package com.exampleLMS.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exampleLMS.demo.model.Transaction;
import com.exampleLMS.demo.service.TransactionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TransactionController {
    
    private final TransactionService transactionService;
    
    @PostMapping("/borrow")
    public ResponseEntity<Transaction> borrowBook(@RequestParam String userId, @RequestParam String bookId) {
        Transaction transaction = transactionService.borrowBook(Long.parseLong(userId), Long.parseLong(bookId));
        return ResponseEntity.ok(transaction);
    }

    @PostMapping("/return")
    public ResponseEntity<Transaction> returnBook(@RequestParam String userId, @RequestParam String bookId) {
        Transaction transaction = transactionService.returnBook(Long.parseLong(userId), Long.parseLong(bookId));
        return ResponseEntity.ok(transaction);
    }

    @PostMapping("/renew")
    public ResponseEntity<Transaction> renewBook(@RequestParam String userId, @RequestParam String bookId) {
        Transaction transaction = transactionService.renewBook(Long.parseLong(userId), Long.parseLong(bookId));
        return ResponseEntity.ok(transaction);
    }

    @PostMapping("/reserve")
    public ResponseEntity<Transaction> reserveBook(@RequestParam String userId, @RequestParam String bookId) {
        Transaction transaction = transactionService.reserveBook(Long.parseLong(userId), Long.parseLong(bookId));
        return ResponseEntity.ok(transaction);
    }

    @PostMapping("/reserve/cancel")
    public ResponseEntity<Void> cancelReservation(@RequestParam String userId, @RequestParam String bookId) {
        transactionService.cancelReservation(Long.parseLong(userId), Long.parseLong(bookId));
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Transaction>> getUserTransactions(@PathVariable String userId) {
        List<Transaction> transactions = transactionService.getUserTransactions(userId);
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/user/{userId}/active")
    public ResponseEntity<List<Transaction>> getUserActiveTransactions(@PathVariable String userId) {
        List<Transaction> transactions = transactionService.getUserActiveTransactions(userId);
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/user/{userId}/overdue")
    public ResponseEntity<List<Transaction>> getUserOverdueTransactions(@PathVariable String userId) {
        List<Transaction> transactions = transactionService.getUserOverdueTransactions(userId);
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/user/{userId}/borrowed")
    public ResponseEntity<List<Transaction>> getUserBorrowedBooks(@PathVariable String userId) {
        List<Transaction> transactions = transactionService.getUserBorrowedBooks(userId);
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/user/{userId}/reserved")
    public ResponseEntity<List<Transaction>> getUserReservedBooks(@PathVariable String userId) {
        List<Transaction> transactions = transactionService.getUserReservedBooks(userId);
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<Transaction>> getBookTransactions(@PathVariable String bookId) {
        List<Transaction> transactions = transactionService.getBookTransactions(bookId);
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/overdue")
    public ResponseEntity<List<Transaction>> getOverdueTransactions() {
        List<Transaction> transactions = transactionService.getOverdueTransactions();
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/fines")
    public ResponseEntity<List<Transaction>> getTransactionsWithFines() {
        List<Transaction> transactions = transactionService.getTransactionsWithFines();
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/fines/user/{userId}")
    public ResponseEntity<List<Transaction>> getUserTransactionsWithFines(@PathVariable String userId) {
        List<Transaction> transactions = transactionService.getUserTransactionsWithFines(userId);
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/fines/unpaid")
    public ResponseEntity<List<Transaction>> getUnpaidFines() {
        List<Transaction> transactions = transactionService.getUnpaidFines();
        return ResponseEntity.ok(transactions);
    }
    
    @GetMapping("/fines/unpaid/user/{userId}")
    public ResponseEntity<List<Transaction>> getUserUnpaidFines(@PathVariable String userId) {
        List<Transaction> transactions = transactionService.getUserUnpaidFines(userId);
        return ResponseEntity.ok(transactions);
    }
    
    @PostMapping("/fines/pay/{transactionId}")
    public ResponseEntity<Void> payFine(@PathVariable Long transactionId, @RequestParam double amount) {
        transactionService.payFine(transactionId, amount);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/process/overdue")
    public ResponseEntity<Void> processOverdueBooks() {
        transactionService.processOverdueBooks();
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/process/reservations")
    public ResponseEntity<Void> processReservations() {
        transactionService.processReservations();
        return ResponseEntity.ok().build();
    }
    
    // Statistics endpoints
    @GetMapping("/stats/total-borrows")
    public ResponseEntity<Long> getTotalBorrows() {
        long totalBorrows = transactionService.getTotalBorrows();
        return ResponseEntity.ok(totalBorrows);
    }
    
    @GetMapping("/stats/total-returns")
    public ResponseEntity<Long> getTotalReturns() {
        long totalReturns = transactionService.getTotalReturns();
        return ResponseEntity.ok(totalReturns);
    }
    
    @GetMapping("/stats/total-reservations")
    public ResponseEntity<Long> getTotalReservations() {
        long totalReservations = transactionService.getTotalReservations();
        return ResponseEntity.ok(totalReservations);
    }
    
    @GetMapping("/stats/overdue-count")
    public ResponseEntity<Long> getOverdueTransactionsCount() {
        long overdueCount = transactionService.getOverdueTransactionsCount();
        return ResponseEntity.ok(overdueCount);
    }
    
    @GetMapping("/stats/fines-count")
    public ResponseEntity<Long> getTransactionsWithFinesCount() {
        long finesCount = transactionService.getTransactionsWithFinesCount();
        return ResponseEntity.ok(finesCount);
    }
} 