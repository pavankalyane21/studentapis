package com.yourname.studentapi.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.yourname.studentapi.model.Student;

@Repository
public class StudentRepository {
	
	
	private List<Student> students = new ArrayList<>();
	
	
	public List<Student> findAll(){
		return students;
	}
	
	public Optional<Student> findById(Long Id){
		return students.stream()
				       .filter(student -> student.getId().equals(Id))
				       .findFirst();
	
	}
	
	public Student save(Student student) {
	    students.add(student);
	    return student;
	}
	
	public void delete(Student student) {
	    students.remove(student);
	}
	
	public List<Student> findByCourse(String course) {

	    return students.stream()
	            .filter(student -> student.getCourse().equalsIgnoreCase(course))
	            .toList();
	}
}
