package com.exampleLMS.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.exampleLMS.demo.model.Book;
import com.exampleLMS.demo.model.BookReview;
import com.exampleLMS.demo.model.User;
import com.exampleLMS.demo.repository.BookRepository;
import com.exampleLMS.demo.repository.BookReviewRepository;
import com.exampleLMS.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookService {
    
    private final BookRepository bookRepository;
    private final BookReviewRepository bookReviewRepository;
    private final UserRepository userRepository;
    
    public Book addBook(Book book) {
        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new RuntimeException("Book with ISBN " + book.getIsbn() + " already exists");
        }
        
        book.setCreatedAt(LocalDateTime.now());
        book.setUpdatedAt(LocalDateTime.now());
        
        return bookRepository.save(book);
    }
    
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }
    
    public Optional<Book> getBookByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }
    
    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }
    
    public List<Book> getBooksBySubject(String subject) {
        return bookRepository.findBySubject(subject);
    }
    
    public List<Book> getBooksByPublisher(String publisher) {
        return bookRepository.findByPublisher(publisher);
    }
    
    public List<Book> getAvailableBooks() {
        return bookRepository.findAvailableBooks();
    }
    
    public List<Book> getUnavailableBooks() {
        return bookRepository.findUnavailableBooks();
    }
    
    public List<Book> getBorrowedBooks() {
        return bookRepository.findBorrowedBooks();
    }
    
    public List<Book> getBooksByCourse(String courseCode) {
        return bookRepository.findByCourse(courseCode);
    }
    
    public List<Book> getRequiredCourseBooks() {
        return bookRepository.findRequiredCourseBooks();
    }
    
    public List<Book> getRestrictedBooks() {
        return bookRepository.findRestrictedBooks();
    }
    
    public List<Book> getBooksByAllowedRole(String role) {
        return bookRepository.findByAllowedRole(role);
    }
    
    public List<Book> getBooksByTag(String tag) {
        return bookRepository.findByTag(tag);
    }
    
    public List<Book> getBooksByCategory(String category) {
        return bookRepository.findByCategory(category);
    }
    
    public Page<Book> searchBooks(String searchTerm, Pageable pageable) {
        return bookRepository.searchBooks(searchTerm, pageable);
    }
    
    public List<Book> searchAvailableBooksByTitle(String title) {
        return bookRepository.searchAvailableBooksByTitle(title);
    }
    
    public List<Book> searchAvailableBooksByAuthor(String author) {
        return bookRepository.searchAvailableBooksByAuthor(author);
    }
    
    public List<Book> searchAvailableBooksBySubject(String subject) {
        return bookRepository.searchAvailableBooksBySubject(subject);
    }
    
    public List<Book> getPopularBooks() {
        return bookRepository.findPopularBooks();
    }
    
    public List<Book> getBooksByMinimumRating(double rating) {
        return bookRepository.findBooksByMinimumRating(rating);
    }
    
    public List<Book> getNewBooks(LocalDateTime since) {
        return bookRepository.findNewBooks(since);
    }
    
    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setPublisher(bookDetails.getPublisher());
        book.setEdition(bookDetails.getEdition());
        book.setPublicationYear(bookDetails.getPublicationYear());
        book.setSubject(bookDetails.getSubject());
        book.setDescription(bookDetails.getDescription());
        book.setSummary(bookDetails.getSummary());
        book.setLocation(bookDetails.getLocation());
        book.setCallNumber(bookDetails.getCallNumber());
        book.setBookType(bookDetails.getBookType());
        book.setIsRestricted(bookDetails.isRestricted());
        book.setAllowedRoles(bookDetails.getAllowedRoles());
        book.setRelatedCourses(bookDetails.getRelatedCourses());
        book.setIsCourseRequired(bookDetails.isCourseRequired());
        book.setFormat(bookDetails.getFormat());
        book.setLanguage(bookDetails.getLanguage());
        book.setPages(bookDetails.getPages());
        book.setCoverImageUrl(bookDetails.getCoverImageUrl());
        book.setTags(bookDetails.getTags());
        book.setCategories(bookDetails.getCategories());
        book.setUpdatedAt(LocalDateTime.now());
        
        return bookRepository.save(book);
    }
    
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found");
        }
        bookRepository.deleteById(id);
    }
    
    public void updateBookAvailability(Long bookId, int change) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.updateAvailability(change);
        book.setUpdatedAt(LocalDateTime.now());

        bookRepository.save(book);
    }

    public void incrementBookBorrows(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.incrementBorrows();
        book.setUpdatedAt(LocalDateTime.now());

        bookRepository.save(book);
    }

    public void incrementBookReservations(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.incrementReservations();
        book.setUpdatedAt(LocalDateTime.now());

        bookRepository.save(book);
    }

    public void updateBookRating(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        List<BookReview> approvedReviews = bookReviewRepository.findApprovedReviewsByBook(bookId.toString());

        if (!approvedReviews.isEmpty()) {
            double averageRating = approvedReviews.stream()
                    .mapToInt(BookReview::getRating)
                    .average()
                    .orElse(0.0);

            book.setAverageRating(averageRating);
            book.setTotalReviews(approvedReviews.size());
            book.setUpdatedAt(LocalDateTime.now());

            bookRepository.save(book);
        }
    }
    
    // Book recommendations for students
    public List<Book> getBookRecommendationsForStudent(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<Book> recommendations = new java.util.ArrayList<>();

        // Get books related to student's courses
        if (student.getEnrolledCourses() != null) {
            for (String course : student.getEnrolledCourses()) {
                recommendations.addAll(bookRepository.findByCourse(course));
            }
        }

        // Get books by subject if student has a major
        if (student.getMajor() != null) {
            recommendations.addAll(bookRepository.findBySubject(student.getMajor()));
        }

        // Get popular books
        recommendations.addAll(bookRepository.findPopularBooks());

        // Get highly rated books
        recommendations.addAll(bookRepository.findBooksByMinimumRating(4.0));

        // Remove duplicates and unavailable books
        return recommendations.stream()
                .distinct()
                .filter(Book::isAvailable)
                .limit(10)
                .toList();
    }

    // Book recommendations for teachers
    public List<Book> getBookRecommendationsForTeacher(Long teacherId) {
        User teacher = userRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        List<Book> recommendations = new java.util.ArrayList<>();

        // Get books related to teacher's subjects
        if (teacher.getTeachingSubjects() != null) {
            for (String subject : teacher.getTeachingSubjects()) {
                recommendations.addAll(bookRepository.findBySubject(subject));
            }
        }

        // Get restricted books (teachers have access)
        recommendations.addAll(bookRepository.findRestrictedBooks());

        // Get reference books
        recommendations.addAll(bookRepository.findByBookType("REFERENCE"));

        // Get new books
        recommendations.addAll(bookRepository.findNewBooks(LocalDateTime.now().minusMonths(3)));

        // Remove duplicates
        return recommendations.stream()
                .distinct()
                .limit(10)
                .toList();
    }
    
    public boolean isBookAvailable(Long bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        return book.isAvailable();
    }

    public boolean canUserAccessBook(Long bookId, String userRole) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (!book.isRestricted()) {
            return true;
        }

        return book.getAllowedRoles() != null && book.getAllowedRoles().contains(userRole);
    }
} 