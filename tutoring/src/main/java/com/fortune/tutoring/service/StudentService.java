package com.fortune.tutoring.service;
import com.fortune.tutoring.dto.StudentDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface StudentService {

    StudentDTO createStudent(StudentDTO studentDTO);
    
    StudentDTO getStudentById(Long id);
    
    Page<StudentDTO> getAllStudents(Pageable pageable);
    
    StudentDTO updateStudent(Long id, StudentDTO studentDTO);
    
    void deleteStudent(Long id);
    
    // Search and filter operations
    Page<StudentDTO> searchStudents(String keyword, Pageable pageable);
    
    Page<StudentDTO> filterStudents(
        String university,
        String major,
        Integer yearOfStudy,
        String educationLevel,
        Boolean active,
        Pageable pageable
    );
    
    Page<StudentDTO> getStudentsByUniversity(String university, Pageable pageable);
    
    Page<StudentDTO> getStudentsByMajor(String major, Pageable pageable);
    
    Page<StudentDTO> getStudentsByYearOfStudy(Integer yearOfStudy, Pageable pageable);
    
    Page<StudentDTO> getStudentsByEducationLevel(String educationLevel, Pageable pageable);
    
    Page<StudentDTO> getActiveStudents(Pageable pageable);
    
    // Aps score operations
    List<StudentDTO> getStudentsByGpaRange(Double minGpa, Double maxGpa);
    
    List<StudentDTO> getStudentsAboveGpa(Double gpa);
    
    // Date range operations
    List<StudentDTO> getStudentsByEnrollmentDateRange(LocalDateTime startDate, LocalDateTime endDate);
    
    // Statistics
    Long countStudentsByUniversity(String university);
    
    Long countStudentsByMajor(String major);
    
    Long countStudentsByEducationLevel(String educationLevel);
    
    Double getAverageGpaByMajor(String major);
    
    // Get distinct values for filtering
    List<String> getAllUniversities();
    
    List<String> getAllMajors();
    
    List<String> getAllEducationLevels();
    
    // Advanced search with specification
    Page<StudentDTO> advancedSearch(Map<String, Object> searchCriteria, Pageable pageable);
}
