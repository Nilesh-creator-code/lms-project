package com.exampleLMS.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exampleLMS.demo.model.ReadingList;

@Repository
public interface ReadingListRepository extends JpaRepository<ReadingList, Long> {

    List<ReadingList> findByCreatedBy(String createdBy);
    List<ReadingList> findBySubject(String subject);
    List<ReadingList> findByCourseCode(String courseCode);
    List<ReadingList> findByGrade(String grade);
    List<ReadingList> findByIsActive(boolean isActive);
    List<ReadingList> findByIsPublic(boolean isPublic);

    @Query("SELECT rl FROM ReadingList rl WHERE rl.createdBy = ?1 AND rl.isActive = true")
    List<ReadingList> findActiveReadingListsByTeacher(String teacherId);

    @Query("SELECT rl FROM ReadingList rl WHERE rl.isPublic = true AND rl.isActive = true")
    List<ReadingList> findPublicReadingLists();

    @Query("SELECT rl FROM ReadingList rl WHERE ?1 MEMBER OF rl.allowedStudentIds AND rl.isActive = true")
    List<ReadingList> findReadingListsForStudent(String studentId);

    @Query("SELECT rl FROM ReadingList rl WHERE ?1 MEMBER OF rl.allowedCourseCodes AND rl.isActive = true")
    List<ReadingList> findReadingListsByCourse(String courseCode);

    @Query("SELECT rl FROM ReadingList rl WHERE LOWER(rl.title) LIKE LOWER(CONCAT('%', ?1, '%')) OR LOWER(rl.description) LIKE LOWER(CONCAT('%', ?1, '%')) OR LOWER(rl.subject) LIKE LOWER(CONCAT('%', ?1, '%'))")
    List<ReadingList> searchReadingLists(String searchTerm);

    @Query("SELECT rl FROM ReadingList rl WHERE ?1 MEMBER OF rl.bookIds")
    List<ReadingList> findReadingListsContainingBook(String bookId);

    @Query("SELECT rl FROM ReadingList rl WHERE rl.createdAt >= ?1")
    List<ReadingList> findRecentReadingLists(java.time.LocalDateTime since);
}
