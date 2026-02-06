package com.fortune.tutoring.service;
import com.fortune.tutoring.model.Student;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StudentSpecification {

    public static Specification<Student> filterByCriteria(Map<String, Object> criteria) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            if (criteria.containsKey("firstName") && criteria.get("firstName") != null) {
                predicates.add(criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("firstName")),
                    "%" + criteria.get("firstName").toString().toLowerCase() + "%"
                ));
            }
            
            if (criteria.containsKey("lastName") && criteria.get("lastName") != null) {
                predicates.add(criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("lastName")),
                    "%" + criteria.get("lastName").toString().toLowerCase() + "%"
                ));
            }
            
            if (criteria.containsKey("email") && criteria.get("email") != null) {
                predicates.add(criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("email")),
                    "%" + criteria.get("email").toString().toLowerCase() + "%"
                ));
            }
            
            if (criteria.containsKey("university") && criteria.get("university") != null) {
                predicates.add(criteriaBuilder.equal(
                    criteriaBuilder.lower(root.get("university")),
                    criteria.get("university").toString().toLowerCase()
                ));
            }
            
            if (criteria.containsKey("major") && criteria.get("major") != null) {
                predicates.add(criteriaBuilder.equal(
                    criteriaBuilder.lower(root.get("major")),
                    criteria.get("major").toString().toLowerCase()
                ));
            }
            
            if (criteria.containsKey("yearOfStudy") && criteria.get("yearOfStudy") != null) {
                predicates.add(criteriaBuilder.equal(
                    root.get("yearOfStudy"),
                    Integer.valueOf(criteria.get("yearOfStudy").toString())
                ));
            }
            
            if (criteria.containsKey("educationLevel") && criteria.get("educationLevel") != null) {
                predicates.add(criteriaBuilder.equal(
                    root.get("educationLevel"),
                    criteria.get("educationLevel").toString()
                ));
            }
            
            if (criteria.containsKey("active") && criteria.get("active") != null) {
                predicates.add(criteriaBuilder.equal(
                    root.get("active"),
                    Boolean.valueOf(criteria.get("active").toString())
                ));
            }
            
            if (criteria.containsKey("minAps") && criteria.get("minAps") != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                    root.get("Aps"),
                    Double.valueOf(criteria.get("minAps").toString())
                ));
            }
            
            if (criteria.containsKey("maxAps") && criteria.get("maxAps") != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                    root.get("Aps"),
                    Double.valueOf(criteria.get("maxAps").toString())
                ));
            }
            
            if (criteria.containsKey("enrollmentDateFrom") && criteria.get("enrollmentDateFrom") != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                    root.get("enrollmentDate"),
                    (LocalDateTime) criteria.get("enrollmentDateFrom")
                ));
            }
            
            if (criteria.containsKey("enrollmentDateTo") && criteria.get("enrollmentDateTo") != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                    root.get("enrollmentDate"),
                    (LocalDateTime) criteria.get("enrollmentDateTo")
                ));
            }
            
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }


}
