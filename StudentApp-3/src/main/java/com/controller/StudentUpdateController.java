package com.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Student;
import com.service.StudentService;

@RequestMapping("/students")
@Controller
public class StudentUpdateController {

	 @Autowired
	private StudentService service;
	
	 @GetMapping("/update/{id}")
	public String updateStudentForm(@PathVariable int id,Model model) {
		 Student s = service.fetchByStudent(id);
		 model.addAttribute("stud", s);
	        return "studentupdate";
	}
	
	
	
	// @RequestMapping(value = "/update", method = RequestMethod.POST)
			@PostMapping("/update")
				public String updateRecord(@ModelAttribute("stud") Student student){
					service.modifyStudent(student);
					System.out.println("Student Updated Successfully..");
					return "redirect:/students/show";
					
				}
}
