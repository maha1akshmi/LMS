package com.example.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.lms.entity.Course;
import com.example.lms.entity.Progress;
import com.example.lms.entity.User;

public interface ProgressRepository  extends JpaRepository<Progress,Long>{
    Progress findByUserAndCourse(User user,Course course);
}
