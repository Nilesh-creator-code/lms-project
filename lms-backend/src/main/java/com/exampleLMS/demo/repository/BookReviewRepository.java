package com.exampleLMS.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exampleLMS.demo.model.BookReview;

@Repository
public interface BookReviewRepository extends JpaRepository<BookReview, Long> {

    List<BookReview> findByBookId(String bookId);
    List<BookReview> findByUserId(String userId);
    List<BookReview> findByRating(Integer rating);
    List<BookReview> findByIsApproved(boolean isApproved);
    List<BookReview> findByReviewType(String reviewType);
    List<BookReview> findByUserRole(String userRole);

    @Query("SELECT br FROM BookReview br WHERE br.bookId = ?1 AND br.isApproved = true")
    List<BookReview> findApprovedReviewsByBook(String bookId);

    @Query("SELECT br FROM BookReview br WHERE br.bookId = ?1 AND br.isApproved = true AND br.rating >= ?2")
    List<BookReview> findApprovedReviewsByBookAndMinRating(String bookId, Integer minRating);

    @Query("SELECT br FROM BookReview br WHERE br.userId = ?1 AND br.isApproved = true")
    List<BookReview> findApprovedReviewsByUser(String userId);

    @Query("SELECT br FROM BookReview br WHERE br.userRole = 'TEACHER' AND br.isApproved = true")
    List<BookReview> findTeacherReviews();

    @Query("SELECT br FROM BookReview br WHERE br.reviewType = 'TEACHER_RECOMMENDATION' AND br.isApproved = true")
    List<BookReview> findTeacherRecommendations();

    @Query("SELECT br FROM BookReview br WHERE br.isFlagged = true")
    List<BookReview> findFlaggedReviews();

    @Query("SELECT br FROM BookReview br WHERE br.isFlagged = true AND br.isApproved = false")
    List<BookReview> findPendingFlaggedReviews();

    @Query("SELECT br FROM BookReview br WHERE br.isApproved = false")
    List<BookReview> findPendingReviews();

    @Query("SELECT br FROM BookReview br WHERE br.bookId = ?1 AND br.userId = ?2")
    Optional<BookReview> findByBookIdAndUserId(String bookId, String userId);

    @Query("SELECT br FROM BookReview br WHERE br.bookId = ?1 AND br.userId = ?2 AND br.isApproved = true")
    Optional<BookReview> findApprovedReviewByBookAndUser(String bookId, String userId);

    // Statistics queries
    @Query("SELECT COUNT(br) FROM BookReview br WHERE br.bookId = ?1 AND br.isApproved = true")
    long countApprovedReviewsByBook(String bookId);

    @Query("SELECT COUNT(br) FROM BookReview br WHERE br.bookId = ?1 AND br.isApproved = true AND br.rating = ?2")
    long countApprovedReviewsByBookAndRating(String bookId, Integer rating);

    @Query("SELECT COUNT(br) FROM BookReview br WHERE br.userRole = 'TEACHER' AND br.isApproved = true")
    long countTeacherReviews();

    @Query("SELECT COUNT(br) FROM BookReview br WHERE br.isFlagged = true")
    long countFlaggedReviews();

    @Query("SELECT COUNT(br) FROM BookReview br WHERE br.isApproved = false")
    long countPendingReviews();

    // Average rating calculation
    @Query("SELECT br.rating FROM BookReview br WHERE br.bookId = ?1 AND br.isApproved = true")
    List<Integer> findRatingsByBook(String bookId);
}
