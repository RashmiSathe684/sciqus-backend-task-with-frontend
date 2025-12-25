package com.sciqus.backendtask.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sciqus.backendtask.entity.Course;
import com.sciqus.backendtask.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

   public Course addCourse(Course course) {
    if (courseRepository.existsByCourseCode(course.getCourseCode())) {
        throw new RuntimeException("Course with this code already exists");
    }
    return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Integer courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }
}
