package com.example.lms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lms.entity.Course;
import com.example.lms.entity.Questions;

public interface QuestionRepository extends JpaRepository<Questions, Long> {
    List<Questions> findByCourse(Course course);
}
