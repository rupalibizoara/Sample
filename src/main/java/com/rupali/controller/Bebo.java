package com.rupali.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Bebo {

	@PostMapping("/Hi-bebo")
	public String Hello() {
		return "i am rupali";
		
	}
}
