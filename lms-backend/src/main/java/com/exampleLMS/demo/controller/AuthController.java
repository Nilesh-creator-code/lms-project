package com.exampleLMS.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exampleLMS.demo.dto.AuthRequest;
import com.exampleLMS.demo.dto.AuthResponse;
import com.exampleLMS.demo.dto.UserRegistrationRequest;
import com.exampleLMS.demo.model.User;
import com.exampleLMS.demo.service.JwtService;
import com.exampleLMS.demo.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {
    
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserService userService;
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        //getting username
        User user = userService.getUserByUsername(request.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        //generating the userToken
        String token = jwtService.generateToken(user);

        //return access with token
        return ResponseEntity.ok(new AuthResponse(token, user.getUsername(), user.getRole(),
                              user.getFullName(), "Authentication successful"));
    }
    
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody UserRegistrationRequest request) {
        AuthResponse response = userService.register(request);          //registering the user by userService
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();       //Fetching the all the user
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/users/role/{role}")
    public ResponseEntity<List<User>> getUsersByRole(@PathVariable String role) {
        List<User> users = userService.getUsersByRole(role);
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/users/students/grade/{grade}")
    public ResponseEntity<List<User>> getStudentsByGrade(@PathVariable String grade) {
        List<User> students = userService.getStudentsByGrade(grade);
        return ResponseEntity.ok(students);
    }
    
    @GetMapping("/users/students/major/{major}")
    public ResponseEntity<List<User>> getStudentsByMajor(@PathVariable String major) {
        List<User> students = userService.getStudentsByMajor(major);
        return ResponseEntity.ok(students);
    }
    
    @GetMapping("/users/teachers/department/{department}")
    public ResponseEntity<List<User>> getTeachersByDepartment(@PathVariable String department) {
        List<User> teachers = userService.getTeachersByDepartment(department);
        return ResponseEntity.ok(teachers);
    }
    
    @GetMapping("/users/students/course/{courseCode}")
    public ResponseEntity<List<User>> getStudentsByCourse(@PathVariable String courseCode) {
        List<User> students = userService.getStudentsByCourse(courseCode);
        return ResponseEntity.ok(students);
    }
    
    @GetMapping("/users/teachers/subject/{subject}")
    public ResponseEntity<List<User>> getTeachersBySubject(@PathVariable String subject) {
        List<User> teachers = userService.getTeachersBySubject(subject);
        return ResponseEntity.ok(teachers);
    }
    
    @GetMapping("/users/overdue")
    public ResponseEntity<List<User>> getUsersWithOverdueBooks() {
        List<User> users = userService.getUsersWithOverdueBooks();
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/users/fines")
    public ResponseEntity<List<User>> getUsersWithFines() {
        List<User> users = userService.getUsersWithFines();
        return ResponseEntity.ok(users);
    }
    
    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        User updatedUser = userService.updateUser(id, userDetails);
        return ResponseEntity.ok(updatedUser);
    }

    @PutMapping("/users/{id}/password")
    public ResponseEntity<User> updatePassword(@PathVariable Long id, @RequestBody String newPassword) {
        User updatedUser = userService.updatePassword(id, newPassword);
        return ResponseEntity.ok(updatedUser);
    }

    @PutMapping("/users/{id}/deactivate")
    public ResponseEntity<Void> deactivateUser(@PathVariable Long id) {
        userService.deactivateUser(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/users/{id}/activate")
    public ResponseEntity<Void> activateUser(@PathVariable Long id) {
        userService.activateUser(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/users/{id}/fines/pay")
    public ResponseEntity<Void> payFines(@PathVariable Long id, @RequestBody double amount) {
        userService.payFines(id, amount);
        return ResponseEntity.ok().build();
    }
}
