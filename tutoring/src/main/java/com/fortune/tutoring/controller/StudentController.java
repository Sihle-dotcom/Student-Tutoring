package com.fortune.tutoring.controller;

import org.springframework.web.bind.annotation.*;
import com.fortune.tutoring.dto.StudentDTO;
import com.fortune.tutoring.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*", maxAge = 3600)

public class StudentController {

    @Autowired
    private StudentService studentService;
    
    // Create a new student
    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('TUTOR')")
    public ResponseEntity<StudentDTO> createStudent(@Valid @RequestBody StudentDTO studentDTO) {
        StudentDTO createdStudent = studentService.createStudent(studentDTO);
        return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
    }
    
    // Get student by ID
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id) {
        StudentDTO student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }
    
    // Get all students with pagination and sorting
    @GetMapping
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<StudentDTO>> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDirection) {
        
        Sort.Direction direction = sortDirection.equalsIgnoreCase("DESC") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<StudentDTO> students = studentService.getAllStudents(pageable);
        return ResponseEntity.ok(students);
    }
    
    // Update student
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TUTOR')")
    public ResponseEntity<StudentDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentDTO studentDTO) {
        StudentDTO updatedStudent = studentService.updateStudent(id, studentDTO);
        return ResponseEntity.ok(updatedStudent);
    }
    
    // Delete student
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, String>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Student deleted successfully");
        return ResponseEntity.ok(response);
    }
    
    // Search students by keyword
    @GetMapping("/search")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<StudentDTO>> searchStudents(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDirection) {
        
        Sort.Direction direction = sortDirection.equalsIgnoreCase("DESC") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<StudentDTO> students = studentService.searchStudents(keyword, pageable);
        return ResponseEntity.ok(students);
    }
    
    // Filter students with multiple criteria
    @GetMapping("/filter")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<StudentDTO>> filterStudents(
            @RequestParam(required = false) String university,
            @RequestParam(required = false) String major,
            @RequestParam(required = false) Integer yearOfStudy,
            @RequestParam(required = false) String educationLevel,
            @RequestParam(required = false) Boolean active,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDirection) {
        
        Sort.Direction direction = sortDirection.equalsIgnoreCase("DESC") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<StudentDTO> students = studentService.filterStudents(
            university, major, yearOfStudy, educationLevel, active, pageable
        );
        return ResponseEntity.ok(students);
    }
    
    // Advanced search with specification
    @PostMapping("/advanced-search")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<StudentDTO>> advancedSearch(
            @RequestBody Map<String, Object> searchCriteria,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDirection) {
        
        Sort.Direction direction = sortDirection.equalsIgnoreCase("DESC") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        
        Page<StudentDTO> students = studentService.advancedSearch(searchCriteria, pageable);
        return ResponseEntity.ok(students);
    }
    
    // Get students by university
    @GetMapping("/university/{university}")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<StudentDTO>> getStudentsByUniversity(
            @PathVariable String university,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentDTO> students = studentService.getStudentsByUniversity(university, pageable);
        return ResponseEntity.ok(students);
    }
    
    // Get students by major
    @GetMapping("/major/{major}")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<StudentDTO>> getStudentsByMajor(
            @PathVariable String major,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentDTO> students = studentService.getStudentsByMajor(major, pageable);
        return ResponseEntity.ok(students);
    }
    
    // Get students by year of study
    @GetMapping("/year/{yearOfStudy}")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<StudentDTO>> getStudentsByYearOfStudy(
            @PathVariable Integer yearOfStudy,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentDTO> students = studentService.getStudentsByYearOfStudy(yearOfStudy, pageable);
        return ResponseEntity.ok(students);
    }
    
    // Get students by education level
    @GetMapping("/education-level/{educationLevel}")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<StudentDTO>> getStudentsByEducationLevel(
            @PathVariable String educationLevel,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentDTO> students = studentService.getStudentsByEducationLevel(educationLevel, pageable);
        return ResponseEntity.ok(students);
    }
    
    // Get active students
    @GetMapping("/active")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<StudentDTO>> getActiveStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentDTO> students = studentService.getActiveStudents(pageable);
        return ResponseEntity.ok(students);
    }
    
    // Get students by GPA range
    @GetMapping("/gpa-range")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<List<StudentDTO>> getStudentsByGpaRange(
            @RequestParam Double minGpa,
            @RequestParam Double maxGpa) {
        
        List<StudentDTO> students = studentService.getStudentsByGpaRange(minGpa, maxGpa);
        return ResponseEntity.ok(students);
    }
    
    // Get students above certain GPA
    @GetMapping("/gpa-above/{gpa}")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<List<StudentDTO>> getStudentsAboveGpa(@PathVariable Double gpa) {
        List<StudentDTO> students = studentService.getStudentsAboveGpa(gpa);
        return ResponseEntity.ok(students);
    }
    
    // Get students by enrollment date range
    @GetMapping("/enrollment-date-range")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<List<StudentDTO>> getStudentsByEnrollmentDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        
        List<StudentDTO> students = studentService.getStudentsByEnrollmentDateRange(startDate, endDate);
        return ResponseEntity.ok(students);
    }
    
    // Statistics endpoints
    @GetMapping("/statistics/count-by-university")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Map<String, Long>> countByUniversity(@RequestParam String university) {
        Long count = studentService.countStudentsByUniversity(university);
        Map<String, Long> response = new HashMap<>();
        response.put("count", count);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/statistics/count-by-major")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Map<String, Long>> countByMajor(@RequestParam String major) {
        Long count = studentService.countStudentsByMajor(major);
        Map<String, Long> response = new HashMap<>();
        response.put("count", count);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/statistics/count-by-education-level")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Map<String, Long>> countByEducationLevel(@RequestParam String educationLevel) {
        Long count = studentService.countStudentsByEducationLevel(educationLevel);
        Map<String, Long> response = new HashMap<>();
        response.put("count", count);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/statistics/average-aps-by-major")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<Map<String, Double>> averageApsByMajor(@RequestParam String major) {
        Double avgAps = studentService.getAverageGpaByMajor(major);
        Map<String, Double> response = new HashMap<>();
        response.put("averageGpa", avgAps);
        return ResponseEntity.ok(response);
    }
    
    // Get filter options
    
    @GetMapping("/filter-options/universities")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<List<String>> getAllUniversities() {
        List<String> universities = studentService.getAllUniversities();
        return ResponseEntity.ok(universities);
    }
    
    @GetMapping("/filter-options/majors")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<List<String>> getAllMajors() {
        List<String> majors = studentService.getAllMajors();
        return ResponseEntity.ok(majors);
    }
    
    @GetMapping("/filter-options/education-levels")
    @PreAuthorize("hasRole('USER') or hasRole('TUTOR') or hasRole('ADMIN')")
    public ResponseEntity<List<String>> getAllEducationLevels() {
        List<String> educationLevels = studentService.getAllEducationLevels();
        return ResponseEntity.ok(educationLevels);
    }



}
