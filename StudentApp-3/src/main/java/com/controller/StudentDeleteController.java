package com.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Student;
import com.service.StudentService;

@RequestMapping("/students")
@Controller
public class StudentDeleteController {
	
	@Autowired
	private StudentService studentservice;
	
//	@RequestMapping("/delete")
//	public String openDeleteForm(Model model) {
//		model.addAttribute("stud", new Student());
//		return "studentdelete";
//	}

	
	// http://localhsot:8080/StudentApp1/students/delete/11
			@GetMapping("/delete/{id}")
			public String deleteRecord(@PathVariable("id") int id){
				studentservice.removeStudent(id);
				System.out.println("Student Deleted Successfully..");
				
				return "redirect:/students/show";
				
			}
}
