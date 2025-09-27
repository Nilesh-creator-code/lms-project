package com.exampleLMS.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.exampleLMS.demo.model.ReadingList;
import com.exampleLMS.demo.model.User;
import com.exampleLMS.demo.repository.ReadingListRepository;
import com.exampleLMS.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReadingListService {
    
    private final ReadingListRepository readingListRepository;
    private final UserRepository userRepository;
    
    public ReadingList createReadingList(ReadingList readingList) {
        User teacher = userRepository.findById(Long.parseLong(readingList.getCreatedBy()))
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        if (!teacher.isTeacher()) {
            throw new RuntimeException("Only teachers can create reading lists");
        }

        readingList.setTeacherName(teacher.getFullName());
        readingList.setCreatedAt(LocalDateTime.now());
        readingList.setUpdatedAt(LocalDateTime.now());
        readingList.setIsActive(true);

        // Set total books count
        if (readingList.getBooks() != null) {
            readingList.setTotalBooks(readingList.getBooks().size());
        }

        return readingListRepository.save(readingList);
    }
    
    public List<ReadingList> getAllReadingLists() {
        return readingListRepository.findAll();
    }
    
    public Optional<ReadingList> getReadingListById(Long id) {
        return readingListRepository.findById(id);
    }
    
    public List<ReadingList> getReadingListsByTeacher(String teacherId) {
        return readingListRepository.findByCreatedBy(teacherId);
    }
    
    public List<ReadingList> getActiveReadingListsByTeacher(String teacherId) {
        return readingListRepository.findActiveReadingListsByTeacher(teacherId);
    }
    
    public List<ReadingList> getPublicReadingLists() {
        return readingListRepository.findPublicReadingLists();
    }
    
    public List<ReadingList> getReadingListsForStudent(String studentId) {
        return readingListRepository.findReadingListsForStudent(studentId);
    }
    
    public List<ReadingList> getReadingListsByCourse(String courseCode) {
        return readingListRepository.findReadingListsByCourse(courseCode);
    }
    
    public List<ReadingList> getReadingListsBySubject(String subject) {
        return readingListRepository.findBySubject(subject);
    }
    
    public List<ReadingList> getReadingListsByGrade(String grade) {
        return readingListRepository.findByGrade(grade);
    }
    
    public List<ReadingList> searchReadingLists(String searchTerm) {
        return readingListRepository.searchReadingLists(searchTerm);
    }
    
    public List<ReadingList> getReadingListsContainingBook(String bookId) {
        return readingListRepository.findReadingListsContainingBook(bookId);
    }
    
    public List<ReadingList> getRecentReadingLists(int days) {
        LocalDateTime since = LocalDateTime.now().minusDays(days);
        return readingListRepository.findRecentReadingLists(since);
    }
    
    public ReadingList updateReadingList(Long id, ReadingList readingListDetails) {
        ReadingList readingList = readingListRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reading list not found"));

        readingList.setTitle(readingListDetails.getTitle());
        readingList.setDescription(readingListDetails.getDescription());
        readingList.setSubject(readingListDetails.getSubject());
        readingList.setCourseCode(readingListDetails.getCourseCode());
        readingList.setGrade(readingListDetails.getGrade());
        readingList.setBookIds(readingListDetails.getBookIds());
        readingList.setBooks(readingListDetails.getBooks());
        readingList.setIsPublic(readingListDetails.isPublic());
        readingList.setAllowedStudentIds(readingListDetails.getAllowedStudentIds());
        readingList.setAllowedCourseCodes(readingListDetails.getAllowedCourseCodes());
        readingList.setUpdatedAt(LocalDateTime.now());

        // Update total books count
        if (readingList.getBooks() != null) {
            readingList.setTotalBooks(readingList.getBooks().size());
        }

        return readingListRepository.save(readingList);
    }

    public void deleteReadingList(Long id) {
        if (!readingListRepository.existsById(id)) {
            throw new RuntimeException("Reading list not found");
        }
        readingListRepository.deleteById(id);
    }

    public void deactivateReadingList(Long id) {
        ReadingList readingList = readingListRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reading list not found"));

        readingList.setIsActive(false);
        readingList.setUpdatedAt(LocalDateTime.now());

        readingListRepository.save(readingList);
    }

    public void activateReadingList(Long id) {
        ReadingList readingList = readingListRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reading list not found"));

        readingList.setIsActive(true);
        readingList.setUpdatedAt(LocalDateTime.now());

        readingListRepository.save(readingList);
    }

    public void addBookToReadingList(Long readingListId, ReadingList.ReadingListBook book) {
        ReadingList readingList = readingListRepository.findById(readingListId)
                .orElseThrow(() -> new RuntimeException("Reading list not found"));

        if (readingList.getBooks() == null) {
            readingList.setBooks(new java.util.ArrayList<>());
        }

        readingList.getBooks().add(book);
        readingList.setTotalBooks(readingList.getBooks().size());
        readingList.setUpdatedAt(LocalDateTime.now());

        readingListRepository.save(readingList);
    }

    public void removeBookFromReadingList(Long readingListId, String bookId) {
        ReadingList readingList = readingListRepository.findById(readingListId)
                .orElseThrow(() -> new RuntimeException("Reading list not found"));

        if (readingList.getBooks() != null) {
            readingList.getBooks().removeIf(book -> book.getBookId().equals(bookId));
            readingList.setTotalBooks(readingList.getBooks().size());
            readingList.setUpdatedAt(LocalDateTime.now());

            readingListRepository.save(readingList);
        }
    }

    public void addStudentToReadingList(Long readingListId, String studentId) {
        ReadingList readingList = readingListRepository.findById(readingListId)
                .orElseThrow(() -> new RuntimeException("Reading list not found"));

        if (readingList.getAllowedStudentIds() == null) {
            readingList.setAllowedStudentIds(new java.util.ArrayList<>());
        }

        if (!readingList.getAllowedStudentIds().contains(studentId)) {
            readingList.getAllowedStudentIds().add(studentId);
            readingList.setTotalStudents(readingList.getAllowedStudentIds().size());
            readingList.setUpdatedAt(LocalDateTime.now());

            readingListRepository.save(readingList);
        }
    }

    public void removeStudentFromReadingList(Long readingListId, String studentId) {
        ReadingList readingList = readingListRepository.findById(readingListId)
                .orElseThrow(() -> new RuntimeException("Reading list not found"));

        if (readingList.getAllowedStudentIds() != null) {
            readingList.getAllowedStudentIds().remove(studentId);
            readingList.setTotalStudents(readingList.getAllowedStudentIds().size());
            readingList.setUpdatedAt(LocalDateTime.now());

            readingListRepository.save(readingList);
        }
    }
} 