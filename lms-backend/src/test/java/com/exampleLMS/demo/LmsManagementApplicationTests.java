package com.exampleLMS.demo;

import com.exampleLMS.demo.model.Book;
import com.exampleLMS.demo.model.User;
import com.exampleLMS.demo.repository.BookRepository;
import com.exampleLMS.demo.repository.UserRepository;
import com.exampleLMS.demo.service.BookService;
import com.exampleLMS.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LmsManagementApplicationTests {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookService bookService;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void contextLoads() {
        // Test that the Spring context loads successfully
        assertNotNull(bookRepository);
        assertNotNull(userRepository);
        assertNotNull(bookService);
        assertNotNull(userService);
    }

    @Test
    void testBookCreation() {
        // Test book creation functionality
        Book book = new Book();
        book.setTitle("Test Book");
        book.setAuthor("Test Author");
        book.setIsbn("978-1234567890");
        book.setSubject("Test Subject");
        book.setTotalCopies(5);
        book.setAvailableCopies(5);
        book.setStatus("AVAILABLE");

        Book savedBook = bookRepository.save(book);
        assertNotNull(savedBook.getId());
        assertEquals("Test Book", savedBook.getTitle());
        assertEquals("Test Author", savedBook.getAuthor());
        assertTrue(savedBook.isAvailable());
    }

    @Test
    void testUserCreation() {
        // Test user creation functionality
        User user = new User();
        user.setUsername("testuser");
        user.setPassword(passwordEncoder.encode("password123"));
        user.setEmail("test@example.com");
        user.setFirstName("Test");
        user.setLastName("User");
        user.setRole("STUDENT");
        user.setStudentId("TEST001");
        user.setGrade("Freshman");
        user.setMajor("Computer Science");
        user.setMaxBooksAllowed(5);

        User savedUser = userRepository.save(user);
        assertNotNull(savedUser.getId());
        assertEquals("testuser", savedUser.getUsername());
        assertEquals("STUDENT", savedUser.getRole());
        assertTrue(savedUser.isStudent());
        assertFalse(savedUser.isTeacher());
    }

    @Test
    void testBookAvailability() {
        // Test book availability logic
        Book book = new Book();
        book.setTitle("Availability Test Book");
        book.setAuthor("Test Author");
        book.setIsbn("978-0987654321");
        book.setSubject("Test");
        book.setTotalCopies(3);
        book.setAvailableCopies(2);
        book.setStatus("AVAILABLE");

        Book savedBook = bookRepository.save(book);
        assertTrue(savedBook.isAvailable());
        assertEquals(2, savedBook.getAvailableCopies());

        // Test updating availability
        savedBook.updateAvailability(-1);
        assertEquals(1, savedBook.getAvailableCopies());
        assertTrue(savedBook.isAvailable());

        savedBook.updateAvailability(-1);
        assertEquals(0, savedBook.getAvailableCopies());
        assertFalse(savedBook.isAvailable());
    }

    @Test
    void testUserRoleMethods() {
        // Test user role checking methods
        User student = new User();
        student.setRole("STUDENT");
        assertTrue(student.isStudent());
        assertFalse(student.isTeacher());
        assertFalse(student.isAdmin());

        User teacher = new User();
        teacher.setRole("TEACHER");
        assertFalse(teacher.isStudent());
        assertTrue(teacher.isTeacher());
        assertFalse(teacher.isAdmin());

        User admin = new User();
        admin.setRole("ADMIN");
        assertFalse(admin.isStudent());
        assertFalse(admin.isTeacher());
        assertTrue(admin.isAdmin());
    }

    @Test
    void testBookSearch() {
        // Test book search functionality
        Book book1 = new Book();
        book1.setTitle("Java Programming");
        book1.setAuthor("John Doe");
        book1.setIsbn("978-1111111111");
        book1.setSubject("Computer Science");
        book1.setTotalCopies(5);
        book1.setAvailableCopies(5);
        bookRepository.save(book1);

        Book book2 = new Book();
        book2.setTitle("Python Programming");
        book2.setAuthor("Jane Smith");
        book2.setIsbn("978-2222222222");
        book2.setSubject("Computer Science");
        book2.setTotalCopies(3);
        book2.setAvailableCopies(3);
        bookRepository.save(book2);

        // Test finding books by subject
        var computerScienceBooks = bookRepository.findBySubject("Computer Science");
        assertTrue(computerScienceBooks.size() >= 2);

        // Test finding available books
        var availableBooks = bookRepository.findAvailableBooks();
        assertTrue(availableBooks.size() >= 2);
    }
}
