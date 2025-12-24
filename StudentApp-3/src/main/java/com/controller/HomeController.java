package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	 @GetMapping("/")
	    public String openHomePage() {
	        return "welcome"; // WEB-INF/views/welcome.jsp
	    }

}
