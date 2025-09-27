package com.exampleLMS.demo.model;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    private String username;
    
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @NotBlank(message = "First name is required")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    private String lastName;
    
    private String phoneNumber;
    private String address;
    
    @NotBlank(message = "Role is required")
    private String role; // STUDENT, TEACHER, ADMIN
    
    // Student-specific fields
    private String studentId;
    private String grade;
    private String major;
    @ElementCollection
    private List<String> enrolledCourses;

    // Teacher-specific fields
    private String teacherId;
    private String department;
    @ElementCollection
    private List<String> teachingSubjects;
    
    // Common fields
    private boolean isActive = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Fine-related fields
    private double totalFines = 0.0;
    private boolean hasOverdueBooks = false;
    
    // Borrowing limits
    private int maxBooksAllowed;
    private int currentBooksBorrowed = 0;
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }
    
    @Override
    public boolean isAccountNonExpired() {
        return isActive;
    }
    
    @Override
    public boolean isAccountNonLocked() {
        return isActive;
    }
    
    @Override
    public boolean isCredentialsNonExpired() {
        return isActive;
    }
    
    @Override
    public boolean isEnabled() {
        return isActive;
    }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public boolean isStudent() {
        return "STUDENT".equals(role);
    }
    
    public boolean isTeacher() {
        return "TEACHER".equals(role);
    }
    
    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
}
