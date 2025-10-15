package com.example.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lms.entity.Course;
import com.example.lms.entity.Learning;
import com.example.lms.entity.User;

public interface LearningRepository extends JpaRepository<Learning,Long> {
    Learning findByUserAndCourse(User user,Course course);

}
