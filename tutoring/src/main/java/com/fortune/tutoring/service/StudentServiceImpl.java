package com.fortune.tutoring.service;


import com.fortune.tutoring.dto.StudentDTO;
import com.fortune.tutoring.exception.DuplicateResourceException;
import com.fortune.tutoring.exception.ResourceNotFoundException;
import com.fortune.tutoring.model.Student;
import com.fortune.tutoring.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;
    
    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {
        // Check for duplicates
    if (studentRepository.existsByEmail(studentDTO.getEmail())) {
        throw new DuplicateResourceException("Student with email " + studentDTO.getEmail() + " already exists");
    }
    if (studentRepository.existsByStudentId(studentDTO.getStudentId())) {
        throw new DuplicateResourceException("Student with ID " + studentDTO.getStudentId() + " already exists");
    }
    
    Student student = convertToEntity(studentDTO);
    if (student == null) {
        throw new IllegalArgumentException("Failed to convert StudentDTO to Student entity");
    }
    Student savedStudent = studentRepository.save(student);
    return convertToDTO(savedStudent);
  
    }
    
    @Override
    @Transactional(readOnly = true)
    public StudentDTO getStudentById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Student ID cannot be null");
        }
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return convertToDTO(student);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> getAllStudents(Pageable pageable) {
        if (pageable == null) {
            throw new IllegalArgumentException("Pageable cannot be null");
        }
        return studentRepository.findAll(pageable)
                .map(this::convertToDTO);
    }
    
    @Override
    public StudentDTO updateStudent(Long id, StudentDTO studentDTO) {
        if (id == null) {
            throw new IllegalArgumentException("Student ID cannot be null");
        }
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        
        // Check for duplicate email (if changed)
        if (!existingStudent.getEmail().equals(studentDTO.getEmail()) && 
            studentRepository.existsByEmail(studentDTO.getEmail())) {
            throw new DuplicateResourceException("Student with email " + studentDTO.getEmail() + " already exists");
        }
        
        // Check for duplicate student ID (if changed)
        if (!existingStudent.getStudentId().equals(studentDTO.getStudentId()) && 
            studentRepository.existsByStudentId(studentDTO.getStudentId())) {
            throw new DuplicateResourceException("Student with ID " + studentDTO.getStudentId() + " already exists");
        }
        
        // Update fields
        existingStudent.setFirstName(studentDTO.getFirstName());
        existingStudent.setLastName(studentDTO.getLastName());
        existingStudent.setEmail(studentDTO.getEmail());
        existingStudent.setStudentId(studentDTO.getStudentId());
        existingStudent.setUniversity(studentDTO.getUniversity());
        existingStudent.setMajor(studentDTO.getMajor());
        existingStudent.setYearOfStudy(studentDTO.getYearOfStudy());
        existingStudent.setPhoneNumber(studentDTO.getPhoneNumber());
        existingStudent.setEducationLevel(studentDTO.getEducationLevel());
        existingStudent.setGpa(studentDTO.getGpa());
        existingStudent.setEnrollmentDate(studentDTO.getEnrollmentDate());
        existingStudent.setExpectedGraduation(studentDTO.getExpectedGraduation());
        existingStudent.setAddress(studentDTO.getAddress());
        existingStudent.setEmergencyContact(studentDTO.getEmergencyContact());
        existingStudent.setEmergencyPhone(studentDTO.getEmergencyPhone());
        existingStudent.setActive(studentDTO.getActive());
        existingStudent.setNotes(studentDTO.getNotes());
        
        Student updatedStudent = studentRepository.save(existingStudent);
        return convertToDTO(updatedStudent);
    }
    
    @Override
    public void deleteStudent(Long id) {
         if (id == null) {
        throw new IllegalArgumentException("Student ID cannot be null");
    }
    Student student = studentRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    if (student != null) {
        studentRepository.delete(student);
    }
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> searchStudents(String keyword, Pageable pageable) {
        return studentRepository.searchStudents(keyword, pageable)
        .map(this::convertToDTO);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> filterStudents(String university, String major, Integer yearOfStudy,
        String educationLevel, Boolean active, Pageable pageable) {
        return studentRepository.findByMultipleCriteria(university, major, yearOfStudy, 
        educationLevel, active, pageable)
        .map(this::convertToDTO);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> getStudentsByUniversity(String university, Pageable pageable) {
        return studentRepository.findByUniversity(university, pageable)
                .map(this::convertToDTO);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> getStudentsByMajor(String major, Pageable pageable) {
        return studentRepository.findByMajor(major, pageable)
                .map(this::convertToDTO);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> getStudentsByYearOfStudy(Integer yearOfStudy, Pageable pageable) {
        return studentRepository.findByYearOfStudy(yearOfStudy, pageable)
                .map(this::convertToDTO);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> getStudentsByEducationLevel(String educationLevel, Pageable pageable) {
        return studentRepository.findByEducationLevel(educationLevel, pageable)
                .map(this::convertToDTO);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> getActiveStudents(Pageable pageable) {
        return studentRepository.findByActive(true, pageable)
                .map(this::convertToDTO);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getStudentsByGpaRange(Double minGpa, Double maxGpa) {
        return studentRepository.findByGpaBetween(minGpa, maxGpa)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getStudentsAboveGpa(Double gpa) {
        return studentRepository.findByGpaGreaterThanEqual(gpa)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getStudentsByEnrollmentDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return studentRepository.findByEnrollmentDateBetween(startDate, endDate)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public Long countStudentsByUniversity(String university) {
        return studentRepository.countByUniversity(university);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Long countStudentsByMajor(String major) {
        return studentRepository.countByMajor(major);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Long countStudentsByEducationLevel(String educationLevel) {
        return studentRepository.countByEducationLevel(educationLevel);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Double getAverageGpaByMajor(String major) {
        return studentRepository.getAverageGpaByMajor(major);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<String> getAllUniversities() {
        return studentRepository.findAllUniversities();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<String> getAllMajors() {
        return studentRepository.findAllMajors();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<String> getAllEducationLevels() {
        return studentRepository.findAllEducationLevels();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> advancedSearch(Map<String, Object> searchCriteria, Pageable pageable) {
        if (pageable == null) {
            throw new IllegalArgumentException("Pageable cannot be null");
        }
        return studentRepository.findAll(StudentSpecification.filterByCriteria(searchCriteria), pageable)
                .map(this::convertToDTO);
    }
    
    // Helper methods
    private StudentDTO convertToDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setStudentId(student.getStudentId());
        dto.setUniversity(student.getUniversity());
        dto.setMajor(student.getMajor());
        dto.setYearOfStudy(student.getYearOfStudy());
        dto.setPhoneNumber(student.getPhoneNumber());
        dto.setEducationLevel(student.getEducationLevel());
        dto.setGpa(student.getGpa());
        dto.setEnrollmentDate(student.getEnrollmentDate());
        dto.setExpectedGraduation(student.getExpectedGraduation());
        dto.setAddress(student.getAddress());
        dto.setEmergencyContact(student.getEmergencyContact());
        dto.setEmergencyPhone(student.getEmergencyPhone());
        dto.setActive(student.getActive());
        dto.setNotes(student.getNotes());
        dto.setCreatedAt(student.getCreatedAt());
        dto.setUpdatedAt(student.getUpdatedAt());
        return dto;
    }
    
    private Student convertToEntity(StudentDTO dto) {
        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setStudentId(dto.getStudentId());
        student.setUniversity(dto.getUniversity());
        student.setMajor(dto.getMajor());
        student.setYearOfStudy(dto.getYearOfStudy());
        student.setPhoneNumber(dto.getPhoneNumber());
        student.setEducationLevel(dto.getEducationLevel());
        student.setGpa(dto.getGpa());
        student.setEnrollmentDate(dto.getEnrollmentDate());
        student.setExpectedGraduation(dto.getExpectedGraduation());
        student.setAddress(dto.getAddress());
        student.setEmergencyContact(dto.getEmergencyContact());
        student.setEmergencyPhone(dto.getEmergencyPhone());
        student.setActive(dto.getActive() != null ? dto.getActive() : true);
        student.setNotes(dto.getNotes());
        return student;
    }

}
