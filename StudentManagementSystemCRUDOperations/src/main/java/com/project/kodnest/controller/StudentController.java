package com.project.kodnest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.kodnest.entity.Student;
import com.project.kodnest.service.StudentService;

@RestController
public class StudentController {
	
   StudentService studService;
   
   
   
   public StudentController(StudentService studService) {
	this.studService = studService;
    }

    @PostMapping("/create")
   public String createStudent(@RequestBody Student st) {
	   studService.createStudent(st);
	   return "Student is saved";
	}
	
    @GetMapping("/get/{roll}")
	public Student getStudent(@PathVariable int roll) {
	   return studService.getStudent(roll);
	}
	
    @GetMapping("/getall")
	public List<Student> getAllStudent() {
		return studService.getAllStudent();
		
	}
	
    @PutMapping("/update")
	public String updateStudent(@PathVariable int roll, Student st) {
		st.setRollno(roll);
		studService.updateStudent(st);
		return "Student is updated";
	}
	
    @DeleteMapping("/delete")
	public String deleteStudent(int roll) {
		studService.deleteStudent(roll);
		return "Studend is deleted";
	}
    
    @GetMapping("/getemail/{email}")
    public Student getStudentbyEmail(@PathVariable String email) {
    	return studService.getStudentbyEmail(email);
    }
}
