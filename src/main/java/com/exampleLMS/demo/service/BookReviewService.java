package com.exampleLMS.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.exampleLMS.demo.model.BookReview;
import com.exampleLMS.demo.model.User;
import com.exampleLMS.demo.repository.BookReviewRepository;
import com.exampleLMS.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookReviewService {
    
    private final BookReviewRepository bookReviewRepository;
    private final UserRepository userRepository;
    private final BookService bookService;
    
    public BookReview createReview(BookReview review) {
        User user = userRepository.findById(Long.parseLong(review.getUserId()))
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check if user already reviewed this book
        Optional<BookReview> existingReview = bookReviewRepository
                .findByBookIdAndUserId(review.getBookId(), review.getUserId());
        if (existingReview.isPresent()) {
            throw new RuntimeException("User has already reviewed this book");
        }

        review.setUserName(user.getFullName());
        review.setUserRole(user.getRole());
        review.setCreatedAt(LocalDateTime.now());
        review.setUpdatedAt(LocalDateTime.now());

        // Auto-approve teacher reviews
        if (user.isTeacher()) {
            review.setIsApproved(true);
        }

        BookReview savedReview = bookReviewRepository.save(review);

        // Update book rating
        bookService.updateBookRating(Long.parseLong(review.getBookId()));

        return savedReview;
    }
    
    public List<BookReview> getAllReviews() {
        return bookReviewRepository.findAll();
    }
    
    public Optional<BookReview> getReviewById(Long id) {
        return bookReviewRepository.findById(id);
    }
    
    public List<BookReview> getReviewsByBook(String bookId) {
        return bookReviewRepository.findByBookId(bookId);
    }
    
    public List<BookReview> getApprovedReviewsByBook(String bookId) {
        return bookReviewRepository.findApprovedReviewsByBook(bookId);
    }
    
    public List<BookReview> getReviewsByUser(String userId) {
        return bookReviewRepository.findByUserId(userId);
    }
    
    public List<BookReview> getApprovedReviewsByUser(String userId) {
        return bookReviewRepository.findApprovedReviewsByUser(userId);
    }
    
    public List<BookReview> getReviewsByRating(Integer rating) {
        return bookReviewRepository.findByRating(rating);
    }
    
    public List<BookReview> getTeacherReviews() {
        return bookReviewRepository.findTeacherReviews();
    }
    
    public List<BookReview> getTeacherRecommendations() {
        return bookReviewRepository.findTeacherRecommendations();
    }
    
    public List<BookReview> getPendingReviews() {
        return bookReviewRepository.findPendingReviews();
    }
    
    public List<BookReview> getFlaggedReviews() {
        return bookReviewRepository.findFlaggedReviews();
    }
    
    public List<BookReview> getPendingFlaggedReviews() {
        return bookReviewRepository.findPendingFlaggedReviews();
    }
    
    public BookReview updateReview(Long id, BookReview reviewDetails) {
        BookReview review = bookReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setTitle(reviewDetails.getTitle());
        review.setContent(reviewDetails.getContent());
        review.setRating(reviewDetails.getRating());
        review.setPros(reviewDetails.getPros());
        review.setCons(reviewDetails.getCons());
        review.setRecommendation(reviewDetails.getRecommendation());
        review.setUpdatedAt(LocalDateTime.now());

        // If rating changed, update book rating
        if (!review.getRating().equals(reviewDetails.getRating())) {
            bookService.updateBookRating(Long.parseLong(review.getBookId()));
        }

        return bookReviewRepository.save(review);
    }

    public void deleteReview(Long id) {
        BookReview review = bookReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        bookReviewRepository.deleteById(id);

        // Update book rating after deletion
        bookService.updateBookRating(Long.parseLong(review.getBookId()));
    }

    public void approveReview(Long id) {
        BookReview review = bookReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setIsApproved(true);
        review.setUpdatedAt(LocalDateTime.now());

        bookReviewRepository.save(review);

        // Update book rating after approval
        bookService.updateBookRating(Long.parseLong(review.getBookId()));
    }

    public void rejectReview(Long id, String reason) {
        BookReview review = bookReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setIsApproved(false);
        review.setFlaggedReason(reason);
        review.setUpdatedAt(LocalDateTime.now());

        bookReviewRepository.save(review);
    }

    public void flagReview(Long id, String reason) {
        BookReview review = bookReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setIsFlagged(true);
        review.setFlaggedReason(reason);
        review.setUpdatedAt(LocalDateTime.now());

        bookReviewRepository.save(review);
    }

    public void unflagReview(Long id) {
        BookReview review = bookReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setIsFlagged(false);
        review.setFlaggedReason(null);
        review.setUpdatedAt(LocalDateTime.now());

        bookReviewRepository.save(review);
    }

    public void voteHelpful(Long id) {
        BookReview review = bookReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setHelpfulVotes(review.getHelpfulVotes() + 1);
        review.setTotalVotes(review.getTotalVotes() + 1);
        review.setUpdatedAt(LocalDateTime.now());

        bookReviewRepository.save(review);
    }

    public void voteNotHelpful(Long id) {
        BookReview review = bookReviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        review.setTotalVotes(review.getTotalVotes() + 1);
        review.setUpdatedAt(LocalDateTime.now());

        bookReviewRepository.save(review);
    }
    
    public Optional<BookReview> getUserReviewForBook(String bookId, String userId) {
        return bookReviewRepository.findApprovedReviewByBookAndUser(bookId, userId);
    }
    
    // Statistics methods
    public long getApprovedReviewsCountByBook(String bookId) {
        return bookReviewRepository.countApprovedReviewsByBook(bookId);
    }
    
    public long getReviewsCountByBookAndRating(String bookId, Integer rating) {
        return bookReviewRepository.countApprovedReviewsByBookAndRating(bookId, rating);
    }
    
    public long getTeacherReviewsCount() {
        return bookReviewRepository.countTeacherReviews();
    }
    
    public long getFlaggedReviewsCount() {
        return bookReviewRepository.countFlaggedReviews();
    }
    
    public long getPendingReviewsCount() {
        return bookReviewRepository.countPendingReviews();
    }
} 