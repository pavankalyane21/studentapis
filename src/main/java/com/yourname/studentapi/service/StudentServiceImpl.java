package com.yourname.studentapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yourname.studentapi.model.Student;
import com.yourname.studentapi.repository.StudentRepository;
import com.yourname.studentapi.exception.*;

@Service
public class StudentServiceImpl implements StudentService{
	
	
    private final StudentRepository repository;
	
	public StudentServiceImpl(StudentRepository repository) {
	    this.repository = repository;
	}
	
	
	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	@Override
	public Student getStudentById(Long Id) {
		return repository.findById(Id)
                         .orElseThrow(() -> new StudentNotFoundException( "Student not found with id: " + Id));
	}

	@Override
	public Student createStudent(Student student) {
		
		 if (student.getName() == null || student.getName().trim().isEmpty()) {
		        throw new IllegalArgumentException("Name cannot be empty");
		    }

		    if (student.getEmail() == null || student.getEmail().trim().isEmpty()) {
		        throw new IllegalArgumentException("Email cannot be empty");
		    }

		    return repository.save(student);
	}

	@Override
	public Student updateStudent(Long id, Student student) {
		Student existingStudent = repository.findById(id)
	            .orElseThrow(() ->
	                    new StudentNotFoundException(
	                            "Student not found with id: " + id));

	    existingStudent.setName(student.getName());
	    existingStudent.setEmail(student.getEmail());
	    existingStudent.setCourse(student.getCourse());

	    return existingStudent;
	}

	@Override
	public void deleteStudent(Long id) {
		 Student student = repository
				    .findById(id)
		            .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
              repository.delete(student);
		
	}

	@Override
	public List<Student> getStudentsByCourse(String course) {
		 return repository.findByCourse(course);
	}
	
	

}
