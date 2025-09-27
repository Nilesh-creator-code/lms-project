package com.exampleLMS.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exampleLMS.demo.model.BookReview;
import com.exampleLMS.demo.service.BookReviewService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BookReviewController {
    
    private final BookReviewService bookReviewService;
    
    @PostMapping
    public ResponseEntity<BookReview> createReview(@Valid @RequestBody BookReview review) {
        BookReview savedReview = bookReviewService.createReview(review);
        return ResponseEntity.ok(savedReview);
    }
    
    @GetMapping
    public ResponseEntity<List<BookReview>> getAllReviews() {
        List<BookReview> reviews = bookReviewService.getAllReviews();
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<BookReview> getReviewById(@PathVariable Long id) {
        return bookReviewService.getReviewById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<BookReview>> getReviewsByBook(@PathVariable String bookId) {
        List<BookReview> reviews = bookReviewService.getReviewsByBook(bookId);
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/book/{bookId}/approved")
    public ResponseEntity<List<BookReview>> getApprovedReviewsByBook(@PathVariable String bookId) {
        List<BookReview> reviews = bookReviewService.getApprovedReviewsByBook(bookId);
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookReview>> getReviewsByUser(@PathVariable String userId) {
        List<BookReview> reviews = bookReviewService.getReviewsByUser(userId);
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/user/{userId}/approved")
    public ResponseEntity<List<BookReview>> getApprovedReviewsByUser(@PathVariable String userId) {
        List<BookReview> reviews = bookReviewService.getApprovedReviewsByUser(userId);
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/rating/{rating}")
    public ResponseEntity<List<BookReview>> getReviewsByRating(@PathVariable Integer rating) {
        List<BookReview> reviews = bookReviewService.getReviewsByRating(rating);
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/teachers")
    public ResponseEntity<List<BookReview>> getTeacherReviews() {
        List<BookReview> reviews = bookReviewService.getTeacherReviews();
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/teachers/recommendations")
    public ResponseEntity<List<BookReview>> getTeacherRecommendations() {
        List<BookReview> reviews = bookReviewService.getTeacherRecommendations();
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/pending")
    public ResponseEntity<List<BookReview>> getPendingReviews() {
        List<BookReview> reviews = bookReviewService.getPendingReviews();
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/flagged")
    public ResponseEntity<List<BookReview>> getFlaggedReviews() {
        List<BookReview> reviews = bookReviewService.getFlaggedReviews();
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/flagged/pending")
    public ResponseEntity<List<BookReview>> getPendingFlaggedReviews() {
        List<BookReview> reviews = bookReviewService.getPendingFlaggedReviews();
        return ResponseEntity.ok(reviews);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<BookReview> updateReview(@PathVariable Long id, @Valid @RequestBody BookReview reviewDetails) {
        BookReview updatedReview = bookReviewService.updateReview(id, reviewDetails);
        return ResponseEntity.ok(updatedReview);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        bookReviewService.deleteReview(id);
        return ResponseEntity.ok().build();
    }
    
    @PutMapping("/{id}/approve")
    public ResponseEntity<Void> approveReview(@PathVariable Long id) {
        bookReviewService.approveReview(id);
        return ResponseEntity.ok().build();
    }
    
    @PutMapping("/{id}/reject")
    public ResponseEntity<Void> rejectReview(@PathVariable Long id, @RequestParam String reason) {
        bookReviewService.rejectReview(id, reason);
        return ResponseEntity.ok().build();
    }
    
    @PutMapping("/{id}/flag")
    public ResponseEntity<Void> flagReview(@PathVariable Long id, @RequestParam String reason) {
        bookReviewService.flagReview(id, reason);
        return ResponseEntity.ok().build();
    }
    
    @PutMapping("/{id}/unflag")
    public ResponseEntity<Void> unflagReview(@PathVariable Long id) {
        bookReviewService.unflagReview(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/vote/helpful")
    public ResponseEntity<Void> voteHelpful(@PathVariable Long id) {
        bookReviewService.voteHelpful(id);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/vote/not-helpful")
    public ResponseEntity<Void> voteNotHelpful(@PathVariable Long id) {
        bookReviewService.voteNotHelpful(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/book/{bookId}/user/{userId}")
    public ResponseEntity<BookReview> getUserReviewForBook(@PathVariable String bookId, @PathVariable String userId) {
        return bookReviewService.getUserReviewForBook(bookId, userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    // Statistics endpoints
    @GetMapping("/stats/book/{bookId}/count")
    public ResponseEntity<Long> getApprovedReviewsCountByBook(@PathVariable String bookId) {
        long count = bookReviewService.getApprovedReviewsCountByBook(bookId);
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/stats/book/{bookId}/rating/{rating}/count")
    public ResponseEntity<Long> getReviewsCountByBookAndRating(@PathVariable String bookId, @PathVariable Integer rating) {
        long count = bookReviewService.getReviewsCountByBookAndRating(bookId, rating);
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/stats/teachers/count")
    public ResponseEntity<Long> getTeacherReviewsCount() {
        long count = bookReviewService.getTeacherReviewsCount();
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/stats/flagged/count")
    public ResponseEntity<Long> getFlaggedReviewsCount() {
        long count = bookReviewService.getFlaggedReviewsCount();
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/stats/pending/count")
    public ResponseEntity<Long> getPendingReviewsCount() {
        long count = bookReviewService.getPendingReviewsCount();
        return ResponseEntity.ok(count);
    }
} 