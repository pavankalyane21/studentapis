package com.yourname.studentapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yourname.studentapi.model.Student;
import com.yourname.studentapi.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	private final StudentService studentService;

	public StudentController(StudentService studentService) {
	    this.studentService = studentService;
	}
	
	@GetMapping
	public List<Student> getAllStudents() {
	    return studentService.getAllStudents();
	}
	
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable Long id) {
	    return studentService.getStudentById(id);
	}
	
	@PostMapping
	public ResponseEntity<Student> createStudent(
	        @RequestBody Student student) {

	    Student createdStudent =
	            studentService.createStudent(student);

	    return new ResponseEntity<>(
	            createdStudent,
	            HttpStatus.CREATED);
	}
	
	@PutMapping("/{id}")
	public Student updateStudent(
	        @PathVariable Long id,
	        @RequestBody Student student) {

	    return studentService.updateStudent(id, student);
	}
	
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Long id) {

	    studentService.deleteStudent(id);

	    return "Student deleted successfully";
	}
	
	@GetMapping("/course/{courseName}")
	public List<Student> getStudentsByCourse(
	        @PathVariable String courseName) {

	    return studentService.getStudentsByCourse(courseName);
	}

}
