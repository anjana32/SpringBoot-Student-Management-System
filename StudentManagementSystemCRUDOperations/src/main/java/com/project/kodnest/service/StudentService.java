package com.project.kodnest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.kodnest.entity.Student;
import com.project.kodnest.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	StudentRepository studRepo;
	
	

public StudentService(StudentRepository studRepo) {
		super();
		this.studRepo = studRepo;
	}

    public void createStudent(Student st) {
		studRepo.save(st);
	}
	
	public Student getStudent(int roll) {
		return studRepo.findById(roll).orElse(null);
	}
	
	public List<Student> getAllStudent() {
		return studRepo.findAll();
	}
	
	public void updateStudent(Student st) {
		studRepo.save(st);
	}
	
	public void deleteStudent(int roll) {
		studRepo.deleteById(roll);
	}	
    
	public Student getStudentbyEmail(String email) {
		Student st = studRepo.findByEmail(email);
		return st;
	}
}
