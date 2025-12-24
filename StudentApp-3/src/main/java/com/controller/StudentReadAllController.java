package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.service.StudentService;



@RequestMapping("/students")
@Controller
public class StudentReadAllController {
	
	 @Autowired
	private StudentService service;
	
	 @GetMapping("/show")
	    public String showAll(Model model) {
	        model.addAttribute("list", service.retrieveAllStudents());
	        return "display";
	    }
		
}
