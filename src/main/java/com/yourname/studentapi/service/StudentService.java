package com.yourname.studentapi.service;

import java.util.List;

import com.yourname.studentapi.model.Student;

public interface StudentService {
	
	List<Student> getAllStudents();
	
	Student getStudentById(Long Id);
	
	Student createStudent(Student student);
	
	Student updateStudent(Long id, Student student);
	
	void deleteStudent(Long id);
	
	List<Student> getStudentsByCourse(String course);
	
	
	

}
