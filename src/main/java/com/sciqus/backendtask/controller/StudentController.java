package com.sciqus.backendtask.controller;

import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sciqus.backendtask.entity.Student;
import com.sciqus.backendtask.service.StudentService;
@CrossOrigin
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Add student with course assignment
    @PostMapping
    public Student addStudent(
            @RequestBody Student student,
            @RequestParam Integer courseId) {
        return studentService.addStudent(student, courseId);
    }


    // Get all students with course info
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get students by course
    @GetMapping("/course/{courseId}")
    public List<Student> getStudentsByCourse(@PathVariable Integer courseId) {
        return studentService.getStudentsByCourse(courseId);
    }
}
