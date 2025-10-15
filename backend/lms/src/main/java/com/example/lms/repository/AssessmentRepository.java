package com.example.lms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lms.entity.Assessment;
import com.example.lms.entity.Course;
import com.example.lms.entity.User;

public interface AssessmentRepository extends JpaRepository<Assessment,Long>{
 
    List<Assessment> findByUserAndCourse(User user,Course course);

    List<Assessment> findByUser(User user);
    
}