package com.exampleLMS.demo.controller;

import com.exampleLMS.demo.model.ReadingList;
import com.exampleLMS.demo.service.ReadingListService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/reading-lists")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReadingListController {
    
    private final ReadingListService readingListService;
    
    @PostMapping
    public ResponseEntity<ReadingList> createReadingList(@Valid @RequestBody ReadingList readingList) {
        ReadingList savedReadingList = readingListService.createReadingList(readingList);
        return ResponseEntity.ok(savedReadingList);
    }
    
    @GetMapping
    public ResponseEntity<List<ReadingList>> getAllReadingLists() {
        List<ReadingList> readingLists = readingListService.getAllReadingLists();
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ReadingList> getReadingListById(@PathVariable String id) {
        return readingListService.getReadingListById(Long.valueOf(id))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<ReadingList>> getReadingListsByTeacher(@PathVariable String teacherId) {
        List<ReadingList> readingLists = readingListService.getReadingListsByTeacher(teacherId);
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/teacher/{teacherId}/active")
    public ResponseEntity<List<ReadingList>> getActiveReadingListsByTeacher(@PathVariable String teacherId) {
        List<ReadingList> readingLists = readingListService.getActiveReadingListsByTeacher(teacherId);
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/public")
    public ResponseEntity<List<ReadingList>> getPublicReadingLists() {
        List<ReadingList> readingLists = readingListService.getPublicReadingLists();
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<ReadingList>> getReadingListsForStudent(@PathVariable String studentId) {
        List<ReadingList> readingLists = readingListService.getReadingListsForStudent(studentId);
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/course/{courseCode}")
    public ResponseEntity<List<ReadingList>> getReadingListsByCourse(@PathVariable String courseCode) {
        List<ReadingList> readingLists = readingListService.getReadingListsByCourse(courseCode);
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/subject/{subject}")
    public ResponseEntity<List<ReadingList>> getReadingListsBySubject(@PathVariable String subject) {
        List<ReadingList> readingLists = readingListService.getReadingListsBySubject(subject);
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/grade/{grade}")
    public ResponseEntity<List<ReadingList>> getReadingListsByGrade(@PathVariable String grade) {
        List<ReadingList> readingLists = readingListService.getReadingListsByGrade(grade);
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<ReadingList>> searchReadingLists(@RequestParam String query) {
        List<ReadingList> readingLists = readingListService.searchReadingLists(query);
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<ReadingList>> getReadingListsContainingBook(@PathVariable String bookId) {
        List<ReadingList> readingLists = readingListService.getReadingListsContainingBook(bookId);
        return ResponseEntity.ok(readingLists);
    }
    
    @GetMapping("/recent")
    public ResponseEntity<List<ReadingList>> getRecentReadingLists(@RequestParam(defaultValue = "30") int days) {
        List<ReadingList> readingLists = readingListService.getRecentReadingLists(days);
        return ResponseEntity.ok(readingLists);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ReadingList> updateReadingList(@PathVariable String id, @Valid @RequestBody ReadingList readingListDetails) {
        ReadingList updatedReadingList = readingListService.updateReadingList(Long.valueOf(id), readingListDetails);
        return ResponseEntity.ok(updatedReadingList);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReadingList(@PathVariable String id) {
        readingListService.deleteReadingList(Long.valueOf(id));
        return ResponseEntity.ok().build();
    }
    
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateReadingList(@PathVariable String id) {
        readingListService.deactivateReadingList(Long.valueOf(id));
        return ResponseEntity.ok().build();
    }
    
    @PutMapping("/{id}/activate")
    public ResponseEntity<Void> activateReadingList(@PathVariable String id) {
        readingListService.activateReadingList(Long.valueOf(id));
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/books")
    public ResponseEntity<Void> addBookToReadingList(@PathVariable String id, @RequestBody ReadingList.ReadingListBook book) {
        readingListService.addBookToReadingList(Long.valueOf(id), book);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}/books/{bookId}")
    public ResponseEntity<Void> removeBookFromReadingList(@PathVariable String id, @PathVariable String bookId) {
        readingListService.removeBookFromReadingList(Long.valueOf(id), bookId);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{id}/students/{studentId}")
    public ResponseEntity<Void> addStudentToReadingList(@PathVariable String id, @PathVariable String studentId) {
        readingListService.addStudentToReadingList(Long.valueOf(id), studentId);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}/students/{studentId}")
    public ResponseEntity<Void> removeStudentFromReadingList(@PathVariable String id, @PathVariable String studentId) {
        readingListService.removeStudentFromReadingList(Long.valueOf(id), studentId);
        return ResponseEntity.ok().build();
    }
}
