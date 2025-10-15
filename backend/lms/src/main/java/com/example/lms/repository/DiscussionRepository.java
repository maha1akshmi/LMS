package com.example.lms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lms.entity.Course;
import com.example.lms.entity.Discussion;

public interface DiscussionRepository extends JpaRepository<Discussion,Long> {
    List<Discussion> findByCourse(Course course);
    
}
