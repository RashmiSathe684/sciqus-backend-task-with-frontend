package com.sciqus.backendtask.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sciqus.backendtask.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    Optional<Course> findByCourseCode(String courseCode);
    boolean existsByCourseCode(String courseCode);

}
