package com.spring.actuator.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.spring.actuator.api.entity.Student;
import com.spring.actuator.api.repository.StudentRepository;

@RestController
public class StudentController {
	
	@Autowired
	StudentRepository repo;
	
	//get all the student
	//localhost:8080/students
	@GetMapping("/students")
	public List<Student> getAllStudents()
	{
		List<Student> student=repo.findAll();
		return student;
				
	}
	
	//localhost:8080/students/1
	@GetMapping("/students/{id}")
	public Student getByStudentId(@PathVariable int id)
	{
		Student student=repo.findById(id).get();
		return student;
				
	}

	@PostMapping("/student/add")
	@ResponseStatus(code=HttpStatus.CREATED)
	public void createStudent(@RequestBody Student student)
	{
		
		repo.save(student);
		
	}
	
	@PostMapping("/listofstudent/add")
	@ResponseStatus(code=HttpStatus.CREATED)
	public List<Student> createListStudent(@RequestBody List<Student> student)
	{
		List<Student> student1=repo.saveAll(student);
		
		return  student1;
		
	}
	
	
	@PutMapping("/student/update/{id}")
	public Student updateStdent(@PathVariable int id)
	{
		
		Student student=repo.findById(id).get();
		student.setName("PK PK");
		student.setPercentage(100);
		repo.save(student);
		return student;
	}
	
	@DeleteMapping("/student/delete/{id}")
	public void removeStudent(@PathVariable int id)
	{
		
		Student student=repo.findById(id).get();
		repo.delete(student);
		
	}
	
	
	
	
}
