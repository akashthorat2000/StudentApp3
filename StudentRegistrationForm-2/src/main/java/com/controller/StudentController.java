package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.bean.Student;

@Controller
public class StudentController {

	@RequestMapping("/")
	public String welcomePage() {
		return "welcome";
	}
	
	
	@RequestMapping("/open")
	public String openRegistrationForm(Model model) {
//		Student student = new Student();
//		model.addAttribute("stud", student);
		
		model.addAttribute("stud", new Student());
		return "studform";
	}
	
	@RequestMapping(value = "/save",method = RequestMethod.POST)
	public String savePageForm(@ModelAttribute("stud") Student student) {
		
		System.out.println(student);
		return "display";
	}
}
