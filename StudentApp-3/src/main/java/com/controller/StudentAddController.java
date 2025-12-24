package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Student;
import com.service.StudentService;

@RequestMapping("/students")
@Controller
public class StudentAddController {
	
	@Autowired
	private StudentService service;
	

	
	
	//@RequestMapping(value = "/new", method = RequestMethod.GET)
	@RequestMapping("/add")
	public String studentAddForm(Model model)  {
		model.addAttribute("stud", new Student());
		return "studentadd";	
	}
	
	// @RequestMapping(value = "/save", method = RequestMethod.POST)
	@PostMapping("/save")
		public String  saveRecord(@ModelAttribute("stud") Student student){
			service.addStudent(student);
			System.out.println("Student ADD Successfully...");
			return "redirect:/students/show";
		}		
}
