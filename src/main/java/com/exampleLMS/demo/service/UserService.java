package com.exampleLMS.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.exampleLMS.demo.dto.AuthResponse;
import com.exampleLMS.demo.dto.UserRegistrationRequest;
import com.exampleLMS.demo.model.User;
import com.exampleLMS.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }
    

    
    public AuthResponse register(UserRegistrationRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        
        // Check role-specific ID uniqueness
        if ("STUDENT".equals(request.getRole()) && request.getStudentId() != null) {
            if (userRepository.existsByStudentId(request.getStudentId())) {
                throw new RuntimeException("Student ID already exists");
            }
        }
        
        if ("TEACHER".equals(request.getRole()) && request.getTeacherId() != null) {
            if (userRepository.existsByTeacherId(request.getTeacherId())) {
                throw new RuntimeException("Teacher ID already exists");
            }
        }
        
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setAddress(request.getAddress());
        user.setRole(request.getRole());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        
        // Set role-specific fields
        if ("STUDENT".equals(request.getRole())) {
            user.setStudentId(request.getStudentId());
            user.setGrade(request.getGrade());
            user.setMajor(request.getMajor());
            user.setEnrolledCourses(request.getEnrolledCourses());
            user.setMaxBooksAllowed(5); // Students can borrow 5 books
        } else if ("TEACHER".equals(request.getRole())) {
            user.setTeacherId(request.getTeacherId());
            user.setDepartment(request.getDepartment());
            user.setTeachingSubjects(request.getTeachingSubjects());
            user.setMaxBooksAllowed(10); // Teachers can borrow 10 books
        }
        
        User savedUser = userRepository.save(user);
        
        String token = jwtService.generateToken(savedUser);
        
        return new AuthResponse(token, savedUser.getUsername(), savedUser.getRole(), 
                              savedUser.getFullName(), "Registration successful");
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    public List<User> getUsersByRole(String role) {
        return userRepository.findByRole(role);
    }
    
    public List<User> getStudentsByGrade(String grade) {
        return userRepository.findStudentsByGrade(grade);
    }
    
    public List<User> getStudentsByMajor(String major) {
        return userRepository.findStudentsByMajor(major);
    }
    
    public List<User> getTeachersByDepartment(String department) {
        return userRepository.findTeachersByDepartment(department);
    }
    
    public List<User> getStudentsByCourse(String courseCode) {
        return userRepository.findStudentsByCourse(courseCode);
    }
    
    public List<User> getTeachersBySubject(String subject) {
        return userRepository.findTeachersBySubject(subject);
    }
    
    public List<User> getUsersWithOverdueBooks() {
        return userRepository.findUsersWithOverdueBooks();
    }
    
    public List<User> getUsersWithFines() {
        return userRepository.findUsersWithFines();
    }
    
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setFirstName(userDetails.getFirstName());
        user.setLastName(userDetails.getLastName());
        user.setEmail(userDetails.getEmail());
        user.setPhoneNumber(userDetails.getPhoneNumber());
        user.setAddress(userDetails.getAddress());
        user.setUpdatedAt(LocalDateTime.now());

        // Update role-specific fields
        if (user.isStudent()) {
            user.setGrade(userDetails.getGrade());
            user.setMajor(userDetails.getMajor());
            user.setEnrolledCourses(userDetails.getEnrolledCourses());
        } else if (user.isTeacher()) {
            user.setDepartment(userDetails.getDepartment());
            user.setTeachingSubjects(userDetails.getTeachingSubjects());
        }

        return userRepository.save(user);
    }
    
    public User updatePassword(Long id, String newPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }
    
    public void deactivateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(false);
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);
    }
    
    public void activateUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(true);
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);
    }
    
    public void updateUserFines(Long userId, double fineAmount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setTotalFines(user.getTotalFines() + fineAmount);
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);
    }
    
    public void payFines(Long userId, double amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getTotalFines() >= amount) {
            user.setTotalFines(user.getTotalFines() - amount);
            user.setUpdatedAt(LocalDateTime.now());
            userRepository.save(user);
        } else {
            throw new RuntimeException("Insufficient fine amount to pay");
        }
    }
    
    public void updateBorrowedBooksCount(Long userId, int change) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        int newCount = user.getCurrentBooksBorrowed() + change;
        if (newCount < 0) {
            throw new RuntimeException("Invalid book count");
        }

        user.setCurrentBooksBorrowed(newCount);
        user.setUpdatedAt(LocalDateTime.now());

        userRepository.save(user);
    }
    
    public boolean canBorrowMoreBooks(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return user.getCurrentBooksBorrowed() < user.getMaxBooksAllowed();
    }
}
