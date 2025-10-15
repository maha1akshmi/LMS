package com.example.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lms.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback,Long> {
    
}
