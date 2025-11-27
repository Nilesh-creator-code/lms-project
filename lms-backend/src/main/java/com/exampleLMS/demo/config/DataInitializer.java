package com.exampleLMS.demo.config;

import com.exampleLMS.demo.model.Book;
import com.exampleLMS.demo.model.User;
import com.exampleLMS.demo.repository.BookRepository;
import com.exampleLMS.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:admin123}")
    private String adminPassword;

    @Value("${app.admin.email:admin@example.com}")
    private String adminEmail;
    
    @Override
    public void run(String... args) throws Exception {
        // Only initialize if no books exist
        if (bookRepository.count() == 0) {
            initializeSampleData();
        }
    }
    
    private void initializeSampleData() {
        // Create sample books
        List<Book> sampleBooks = Arrays.asList(
            createBook("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", "Literature", 
                      "A story of the fabulously wealthy Jay Gatsby and his love for the beautiful Daisy Buchanan.", 
                      5, 5, "Fiction", Arrays.asList("classic", "romance", "drama")),
            
            createBook("To Kill a Mockingbird", "Harper Lee", "978-0446310789", "Literature", 
                      "The story of young Scout Finch and her father Atticus in a racially divided Alabama town.", 
                      3, 3, "Fiction", Arrays.asList("classic", "social-justice", "coming-of-age")),
            
            createBook("1984", "George Orwell", "978-0451524935", "Literature", 
                      "A dystopian novel about totalitarianism and surveillance society.", 
                      4, 4, "Fiction", Arrays.asList("dystopian", "political", "science-fiction")),
            
            createBook("Pride and Prejudice", "Jane Austen", "978-0141439518", "Literature", 
                      "The story of Elizabeth Bennet and Mr. Darcy in early 19th century England.", 
                      6, 6, "Fiction", Arrays.asList("romance", "classic", "historical")),
            
            createBook("The Hobbit", "J.R.R. Tolkien", "978-0547928241", "Fantasy", 
                      "Bilbo Baggins embarks on an unexpected journey with thirteen dwarves.", 
                      4, 4, "Fiction", Arrays.asList("fantasy", "adventure", "middle-earth")),
            
            createBook("The Lord of the Rings", "J.R.R. Tolkien", "978-0547928210", "Fantasy", 
                      "The epic tale of Frodo Baggins and the One Ring.", 
                      3, 3, "Fiction", Arrays.asList("fantasy", "epic", "adventure")),
            
            createBook("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "978-0590353427", "Fantasy", 
                      "The first book in the Harry Potter series.", 
                      8, 8, "Fiction", Arrays.asList("fantasy", "magic", "young-adult")),
            
            createBook("The Catcher in the Rye", "J.D. Salinger", "978-0316769488", "Literature", 
                      "Holden Caulfield's journey through New York City.", 
                      5, 5, "Fiction", Arrays.asList("coming-of-age", "classic", "young-adult")),
            
            createBook("Animal Farm", "George Orwell", "978-0451526342", "Literature", 
                      "An allegorical novella about the Russian Revolution.", 
                      4, 4, "Fiction", Arrays.asList("allegory", "political", "satire")),
            
            createBook("The Alchemist", "Paulo Coelho", "978-0062315007", "Fiction", 
                      "A shepherd boy's journey to find his personal legend.", 
                      6, 6, "Fiction", Arrays.asList("philosophy", "adventure", "inspirational")),
            
            // Computer Science Books
            createBook("Clean Code", "Robert C. Martin", "978-0132350884", "Computer Science", 
                      "A handbook of agile software craftsmanship.", 
                      3, 3, "Reference", Arrays.asList("programming", "software-engineering", "best-practices")),
            
            createBook("Design Patterns", "Erich Gamma", "978-0201633610", "Computer Science", 
                      "Elements of Reusable Object-Oriented Software.", 
                      2, 2, "Reference", Arrays.asList("design-patterns", "object-oriented", "software-architecture")),
            
            createBook("The Pragmatic Programmer", "Andrew Hunt", "978-0201616224", "Computer Science", 
                      "Your journey to mastery.", 
                      4, 4, "Reference", Arrays.asList("programming", "career-development", "best-practices")),
            
            createBook("Introduction to Algorithms", "Thomas H. Cormen", "978-0262033848", "Computer Science", 
                      "A comprehensive guide to algorithms and data structures.", 
                      2, 2, "Textbook", Arrays.asList("algorithms", "data-structures", "computer-science")),
            
            createBook("JavaScript: The Good Parts", "Douglas Crockford", "978-0596517748", "Computer Science", 
                      "The good parts of JavaScript and how to use them.", 
                      5, 5, "Reference", Arrays.asList("javascript", "programming", "web-development")),
            
            // Mathematics Books
            createBook("Calculus: Early Transcendentals", "James Stewart", "978-1285741550", "Mathematics", 
                      "A comprehensive calculus textbook.", 
                      6, 6, "Textbook", Arrays.asList("calculus", "mathematics", "textbook")),
            
            createBook("Linear Algebra and Its Applications", "Gilbert Strang", "978-0030105678", "Mathematics", 
                      "An introduction to linear algebra.", 
                      4, 4, "Textbook", Arrays.asList("linear-algebra", "mathematics", "textbook")),
            
            createBook("Discrete Mathematics and Its Applications", "Kenneth H. Rosen", "978-0073383095", "Mathematics", 
                      "A comprehensive guide to discrete mathematics.", 
                      3, 3, "Textbook", Arrays.asList("discrete-mathematics", "mathematics", "textbook")),
            
            // History Books
            createBook("A Brief History of Time", "Stephen Hawking", "978-0553380163", "Science", 
                      "From the Big Bang to Black Holes.", 
                      5, 5, "Non-Fiction", Arrays.asList("physics", "cosmology", "science")),
            
            createBook("Sapiens", "Yuval Noah Harari", "978-0062316097", "History", 
                      "A brief history of humankind.", 
                      7, 7, "Non-Fiction", Arrays.asList("history", "anthropology", "evolution")),
            
            createBook("Guns, Germs, and Steel", "Jared Diamond", "978-0393317558", "History", 
                      "The fates of human societies.", 
                      4, 4, "Non-Fiction", Arrays.asList("history", "anthropology", "geography"))
        );
        
        bookRepository.saveAll(sampleBooks);
        
        // Create sample users (only if no users exist)
        if (userRepository.count() == 0) {
            createSampleUsers();
        }
        
        System.out.println("Sample data initialized successfully!");
        System.out.println("Created " + sampleBooks.size() + " books");
    }
    
    private Book createBook(String title, String author, String isbn, String subject, 
                           String description, int totalCopies, int availableCopies, 
                           String bookType, List<String> tags) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setSubject(subject);
        book.setDescription(description);
        book.setTotalCopies(totalCopies);
        book.setAvailableCopies(availableCopies);
        book.setBookType(bookType);
        book.setTags(tags);
        book.setStatus("AVAILABLE");
        book.setFormat("PRINT");
        book.setLanguage("ENGLISH");
        book.setCreatedAt(LocalDateTime.now());
        book.setUpdatedAt(LocalDateTime.now());
        return book;
    }
    
    private void createSampleUsers() {
        // Create sample students
        User student1 = createUser("john.student", "password123", "john.student@university.edu", 
                                 "John", "Doe", "STUDENT", "STU001", "Sophomore",
                Arrays.asList("CS101", "MATH201", "ENG102"));
        
        User student2 = createUser("jane.student", "password123", "jane.student@university.edu", 
                                 "Jane", "Smith", "STUDENT", "STU002", "Junior",
                Arrays.asList("MATH301", "CS201", "PHYS101"));
        
        // Create sample teachers
        User teacher1 = createUser("dr.brown", "password123", "dr.brown@university.edu", 
                                 "Dr. Robert", "Brown", "TEACHER", "TCH001", "Computer Science", 
                                 Arrays.asList("Programming", "Software Engineering", "Database Systems"));
        
        User teacher2 = createUser("prof.wilson", "password123", "prof.wilson@university.edu", 
                                 "Prof. Sarah", "Wilson", "TEACHER", "TCH002", "Mathematics", 
                                 Arrays.asList("Calculus", "Linear Algebra", "Discrete Mathematics"));
        
        userRepository.saveAll(Arrays.asList(student1, student2, teacher1, teacher2));
        System.out.println("Created 4 sample users (2 students, 2 teachers)");

        // Create a default admin account (constants) if it doesn't exist
        if (!userRepository.existsByUsername(adminUsername)) {
            User admin = new User();
            admin.setUsername(adminUsername);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setEmail(adminEmail);
            admin.setFirstName("System");
            admin.setLastName("Administrator");
            admin.setRole("ADMIN");
            admin.setCreatedAt(java.time.LocalDateTime.now());
            admin.setUpdatedAt(java.time.LocalDateTime.now());
            admin.setActive(true);
            admin.setMaxBooksAllowed(100); // admin doesn't borrow normally
            userRepository.save(admin);
            System.out.println("Created default admin user: " + adminUsername);
        }
    }
    
    private User createUser(String username, String password, String email, String firstName, 
                           String lastName, String role, String id, String field1,
                            List<String> field3) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setRole(role);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        user.setActive(true);
        
        if ("STUDENT".equals(role)) {
            user.setStudentId(id);
            user.setGrade(field1);
//            user.setMajor(field2);
            user.setEnrolledCourses(field3);
            user.setMaxBooksAllowed(5);
        } else if ("TEACHER".equals(role)) {
            user.setTeacherId(id);
            user.setDepartment(field1);
            user.setTeachingSubjects(field3);
            user.setMaxBooksAllowed(10);
        }
        
        return user;
    }
} 