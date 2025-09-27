package com.exampleLMS.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "User ID is required")
    private String userId;
    
    @NotNull(message = "Book ID is required")
    private String bookId;
    
    @NotNull(message = "Transaction type is required")
    private String transactionType; // BORROW, RETURN, RENEW, RESERVE, CANCEL_RESERVATION
    
    private LocalDateTime transactionDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnedDate;
    
    // Fine-related fields
    private double fineAmount = 0.0;
    private boolean finePaid = false;
    private LocalDateTime finePaidDate;
    
    // Status
    private String status = "ACTIVE"; // ACTIVE, COMPLETED, OVERDUE, CANCELLED
    
    // Additional information
    private String notes;
    private String processedBy; // Staff member who processed the transaction
    
    // Book and user information (for quick access)
    private String bookTitle;
    private String bookIsbn;
    private String userName;
    private String userRole;
    
    // Renewal tracking
    private int renewalCount = 0;
    private int maxRenewals = 2;
    
    public boolean isOverdue() {
        return "ACTIVE".equals(status) && dueDate != null && 
               LocalDateTime.now().isAfter(dueDate);
    }
    
    public boolean canBeRenewed() {
        return "ACTIVE".equals(status) && renewalCount < maxRenewals && 
               !isOverdue();
    }
    
    public void incrementRenewalCount() {
        this.renewalCount++;
    }
    
    public void markAsReturned() {
        this.status = "COMPLETED";
        this.returnedDate = LocalDateTime.now();
    }
    
    public void markAsOverdue() {
        this.status = "OVERDUE";
    }
    
    public void calculateFine(double dailyFineRate) {
        if (isOverdue() && returnedDate != null) {
            long overdueDays = java.time.Duration.between(dueDate, returnedDate).toDays();
            this.fineAmount = overdueDays * dailyFineRate;
        }
    }
} 