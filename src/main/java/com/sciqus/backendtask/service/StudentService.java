package com.sciqus.backendtask.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sciqus.backendtask.entity.Course;
import com.sciqus.backendtask.entity.Student;
import com.sciqus.backendtask.repository.CourseRepository;
import com.sciqus.backendtask.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository,
                          CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Student addStudent(Student student, Integer courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.setCourse(course);
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Student> getStudentsByCourse(Integer courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        return studentRepository.findByCourse(course);
    }
}
