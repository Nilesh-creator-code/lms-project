package com.exampleLMS.demo.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exampleLMS.demo.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);
    List<Book> findByAuthor(String author);
    List<Book> findBySubject(String subject);
    List<Book> findByPublisher(String publisher);
    List<Book> findByStatus(String status);
    List<Book> findByBookType(String bookType);
    List<Book> findByFormat(String format);
    List<Book> findByLanguage(String language);

    @Query("SELECT b FROM Book b WHERE b.availableCopies > 0")
    List<Book> findAvailableBooks();

    @Query("SELECT b FROM Book b WHERE b.availableCopies = 0")
    List<Book> findUnavailableBooks();

    @Query("SELECT b FROM Book b WHERE b.totalCopies > 0 AND b.availableCopies = 0")
    List<Book> findBorrowedBooks();

    @Query("SELECT b FROM Book b WHERE ?1 MEMBER OF b.relatedCourses")
    List<Book> findByCourse(String courseCode);

    @Query("SELECT b FROM Book b WHERE b.isCourseRequired = true")
    List<Book> findRequiredCourseBooks();

    @Query("SELECT b FROM Book b WHERE b.isRestricted = true")
    List<Book> findRestrictedBooks();

    @Query("SELECT b FROM Book b WHERE ?1 MEMBER OF b.allowedRoles")
    List<Book> findByAllowedRole(String role);

    @Query("SELECT b FROM Book b WHERE ?1 MEMBER OF b.tags")
    List<Book> findByTag(String tag);

    @Query("SELECT b FROM Book b WHERE ?1 MEMBER OF b.categories")
    List<Book> findByCategory(String category);

    // Search functionality
    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', ?1, '%')) OR LOWER(b.author) LIKE LOWER(CONCAT('%', ?1, '%')) OR LOWER(b.subject) LIKE LOWER(CONCAT('%', ?1, '%')) OR LOWER(b.isbn) LIKE LOWER(CONCAT('%', ?1, '%'))")
    Page<Book> searchBooks(String searchTerm, Pageable pageable);

    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', ?1, '%')) AND b.availableCopies > 0")
    List<Book> searchAvailableBooksByTitle(String title);

    @Query("SELECT b FROM Book b WHERE LOWER(b.author) LIKE LOWER(CONCAT('%', ?1, '%')) AND b.availableCopies > 0")
    List<Book> searchAvailableBooksByAuthor(String author);

    @Query("SELECT b FROM Book b WHERE LOWER(b.subject) LIKE LOWER(CONCAT('%', ?1, '%')) AND b.availableCopies > 0")
    List<Book> searchAvailableBooksBySubject(String subject);

    // Popular books
    @Query("SELECT b FROM Book b WHERE b.totalBorrows > 0")
    List<Book> findPopularBooks();

    @Query("SELECT b FROM Book b WHERE b.averageRating >= ?1")
    List<Book> findBooksByMinimumRating(double rating);

    // New arrivals
    @Query("SELECT b FROM Book b WHERE b.createdAt >= ?1")
    List<Book> findNewBooks(LocalDateTime since);

    boolean existsByIsbn(String isbn);
}
