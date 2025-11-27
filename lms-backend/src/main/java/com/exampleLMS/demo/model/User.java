package com.exampleLMS.demo.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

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

    @Column(name = "is_active")
    private boolean isActive;

    private String phoneNumber;
    private String address;

    private boolean active = true;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Role-specific fields
    private String studentId;
    private String teacherId;
    private String grade;
    private String major;

    @ElementCollection
    private List<String> enrolledCourses = new ArrayList<>();

    @ElementCollection
    private List<String> teachingSubjects = new ArrayList<>();

    private String department;
    private int maxBooksAllowed = 0;

    @NotBlank(message = "Role is required")
    private String role; // STUDENT, TEACHER, ADMIN

    // Fine-related fields
    private double totalFines = 0.0;
    private boolean hasOverdueBooks = false;
    private int currentBooksBorrowed = 0;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        if (role != null) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
        }
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return active;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return active;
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
