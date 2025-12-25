package com.sciqus.backendtask.repository;

import com.sciqus.backendtask.entity.Student;
import com.sciqus.backendtask.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    // Fetch all students for a given course
    List<Student> findByCourse(Course course);
}
