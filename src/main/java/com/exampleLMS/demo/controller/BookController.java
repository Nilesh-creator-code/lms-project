package com.exampleLMS.demo.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

import com.exampleLMS.demo.model.Book;
import com.exampleLMS.demo.service.BookService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BookController {
    
    private final BookService bookService;
    
    @PostMapping
    public ResponseEntity<Book> addBook(@Valid @RequestBody Book book) {
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.ok(savedBook);
    }
    
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return bookService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<Book> getBookByIsbn(@PathVariable String isbn) {
        return bookService.getBookByIsbn(isbn)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/author/{author}")
    public ResponseEntity<List<Book>> getBooksByAuthor(@PathVariable String author) {
        List<Book> books = bookService.getBooksByAuthor(author);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/subject/{subject}")
    public ResponseEntity<List<Book>> getBooksBySubject(@PathVariable String subject) {
        List<Book> books = bookService.getBooksBySubject(subject);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/publisher/{publisher}")
    public ResponseEntity<List<Book>> getBooksByPublisher(@PathVariable String publisher) {
        List<Book> books = bookService.getBooksByPublisher(publisher);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<Book>> getAvailableBooks() {
        List<Book> books = bookService.getAvailableBooks();
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/unavailable")
    public ResponseEntity<List<Book>> getUnavailableBooks() {
        List<Book> books = bookService.getUnavailableBooks();
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/borrowed")
    public ResponseEntity<List<Book>> getBorrowedBooks() {
        List<Book> books = bookService.getBorrowedBooks();
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/course/{courseCode}")
    public ResponseEntity<List<Book>> getBooksByCourse(@PathVariable String courseCode) {
        List<Book> books = bookService.getBooksByCourse(courseCode);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/required")
    public ResponseEntity<List<Book>> getRequiredCourseBooks() {
        List<Book> books = bookService.getRequiredCourseBooks();
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/restricted")
    public ResponseEntity<List<Book>> getRestrictedBooks() {
        List<Book> books = bookService.getRestrictedBooks();
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/role/{role}")
    public ResponseEntity<List<Book>> getBooksByAllowedRole(@PathVariable String role) {
        List<Book> books = bookService.getBooksByAllowedRole(role);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/tag/{tag}")
    public ResponseEntity<List<Book>> getBooksByTag(@PathVariable String tag) {
        List<Book> books = bookService.getBooksByTag(tag);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Book>> getBooksByCategory(@PathVariable String category) {
        List<Book> books = bookService.getBooksByCategory(category);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search")
    public ResponseEntity<Page<Book>> searchBooks(@RequestParam String query, Pageable pageable) {
        Page<Book> books = bookService.searchBooks(query, pageable);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search/available/title")
    public ResponseEntity<List<Book>> searchAvailableBooksByTitle(@RequestParam String title) {
        List<Book> books = bookService.searchAvailableBooksByTitle(title);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search/available/author")
    public ResponseEntity<List<Book>> searchAvailableBooksByAuthor(@RequestParam String author) {
        List<Book> books = bookService.searchAvailableBooksByAuthor(author);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search/available/subject")
    public ResponseEntity<List<Book>> searchAvailableBooksBySubject(@RequestParam String subject) {
        List<Book> books = bookService.searchAvailableBooksBySubject(subject);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/popular")
    public ResponseEntity<List<Book>> getPopularBooks() {
        List<Book> books = bookService.getPopularBooks();
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/rating/{minRating}")
    public ResponseEntity<List<Book>> getBooksByMinimumRating(@PathVariable double minRating) {
        List<Book> books = bookService.getBooksByMinimumRating(minRating);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/new")
    public ResponseEntity<List<Book>> getNewBooks(@RequestParam(defaultValue = "3") int months) {
        LocalDateTime since = LocalDateTime.now().minusMonths(months);
        List<Book> books = bookService.getNewBooks(since);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/recommendations/student/{studentId}")
    public ResponseEntity<List<Book>> getBookRecommendationsForStudent(@PathVariable Long studentId) {
        List<Book> recommendations = bookService.getBookRecommendationsForStudent(studentId);
        return ResponseEntity.ok(recommendations);
    }

    @GetMapping("/recommendations/teacher/{teacherId}")
    public ResponseEntity<List<Book>> getBookRecommendationsForTeacher(@PathVariable Long teacherId) {
        List<Book> recommendations = bookService.getBookRecommendationsForTeacher(teacherId);
        return ResponseEntity.ok(recommendations);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @Valid @RequestBody Book bookDetails) {
        Book updatedBook = bookService.updateBook(id, bookDetails);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/available")
    public ResponseEntity<Boolean> isBookAvailable(@PathVariable Long id) {
        boolean isAvailable = bookService.isBookAvailable(id);
        return ResponseEntity.ok(isAvailable);
    }

    @GetMapping("/{id}/access/{userRole}")
    public ResponseEntity<Boolean> canUserAccessBook(@PathVariable Long id, @PathVariable String userRole) {
        boolean canAccess = bookService.canUserAccessBook(id, userRole);
        return ResponseEntity.ok(canAccess);
    }
}
