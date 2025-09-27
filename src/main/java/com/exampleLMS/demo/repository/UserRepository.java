package com.exampleLMS.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exampleLMS.demo.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByStudentId(String studentId);
    Optional<User> findByTeacherId(String teacherId);

    List<User> findByRole(String role);
    List<User> findByIsActive(boolean isActive);

    @Query("SELECT u FROM User u WHERE u.role = 'STUDENT' AND u.grade = ?1")
    List<User> findStudentsByGrade(String grade);

    @Query("SELECT u FROM User u WHERE u.role = 'STUDENT' AND u.major = ?1")
    List<User> findStudentsByMajor(String major);

    @Query("SELECT u FROM User u WHERE u.role = 'TEACHER' AND u.department = ?1")
    List<User> findTeachersByDepartment(String department);

    @Query("SELECT u FROM User u WHERE u.role = 'STUDENT' AND ?1 MEMBER OF u.enrolledCourses")
    List<User> findStudentsByCourse(String courseCode);

    @Query("SELECT u FROM User u WHERE u.role = 'TEACHER' AND ?1 MEMBER OF u.teachingSubjects")
    List<User> findTeachersBySubject(String subject);

    @Query("SELECT u FROM User u WHERE u.hasOverdueBooks = true")
    List<User> findUsersWithOverdueBooks();

    @Query("SELECT u FROM User u WHERE u.totalFines > 0")
    List<User> findUsersWithFines();

    @Query("SELECT u FROM User u WHERE u.currentBooksBorrowed > 0")
    List<User> findUsersWithBorrowedBooks();

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByStudentId(String studentId);
    boolean existsByTeacherId(String teacherId);
}
