package com.fortune.tutoring.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.fortune.tutoring.model.Student;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>, JpaSpecificationExecutor<Student> {

    // Basic queries
    Optional<Student> findByEmail(String email);
    
    Optional<Student> findByStudentId(String studentId);
    
    // Filtering queries with pagination
    Page<Student> findByUniversity(String university, Pageable pageable);
    
    Page<Student> findByMajor(String major, Pageable pageable);
    
    Page<Student> findByYearOfStudy(Integer yearOfStudy, Pageable pageable);
    
    Page<Student> findByEducationLevel(String educationLevel, Pageable pageable);
    
    Page<Student> findByActive(Boolean active, Pageable pageable);
    
    // Advanced search with multiple criteria
    @Query("SELECT s FROM Student s WHERE " +
           "(:university IS NULL OR LOWER(s.university) = LOWER(:university)) AND " +
           "(:major IS NULL OR LOWER(s.major) = LOWER(:major)) AND " +
           "(:yearOfStudy IS NULL OR s.yearOfStudy = :yearOfStudy) AND " +
           "(:educationLevel IS NULL OR s.educationLevel = :educationLevel) AND " +
           "(:active IS NULL OR s.active = :active)")
    Page<Student> findByMultipleCriteria(
        @Param("university") String university,
        @Param("major") String major,
        @Param("yearOfStudy") Integer yearOfStudy,
        @Param("educationLevel") String educationLevel,
        @Param("active") Boolean active,
        Pageable pageable
    );
    
    // Full-text search
    @Query("SELECT s FROM Student s WHERE " +
           "LOWER(s.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(s.lastName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(s.studentId) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(s.university) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(s.major) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Student> searchStudents(@Param("keyword") String keyword, Pageable pageable);
    
    // Statistics queries
    @Query("SELECT COUNT(s) FROM Student s WHERE s.university = :university")
    Long countByUniversity(@Param("university") String university);
    
    @Query("SELECT COUNT(s) FROM Student s WHERE s.major = :major")
    Long countByMajor(@Param("major") String major);
    
    @Query("SELECT COUNT(s) FROM Student s WHERE s.educationLevel = :educationLevel")
    Long countByEducationLevel(@Param("educationLevel") String educationLevel);
    
    @Query("SELECT AVG(s.gpa) FROM Student s WHERE s.major = :major")
    Double getAverageGpaByMajor(@Param("major") String major);
    
    // Date range queries
    @Query("SELECT s FROM Student s WHERE s.enrollmentDate BETWEEN :startDate AND :endDate")
    List<Student> findByEnrollmentDateBetween(
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    // GPA range queries
    List<Student> findByGpaBetween(Double minGpa, Double maxGpa);
    
    List<Student> findByGpaGreaterThanEqual(Double gpa);
    
    // Existence checks
    boolean existsByEmail(String email);
    
    boolean existsByStudentId(String studentId);
    
    // Get distinct values for filtering
    @Query("SELECT DISTINCT s.university FROM Student s ORDER BY s.university")
    List<String> findAllUniversities();
    
    @Query("SELECT DISTINCT s.major FROM Student s ORDER BY s.major")
    List<String> findAllMajors();
    
    @Query("SELECT DISTINCT s.educationLevel FROM Student s ORDER BY s.educationLevel")
    List<String> findAllEducationLevels();


}
