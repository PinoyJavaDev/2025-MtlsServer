package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecuredServerController {
	
	@GetMapping("/secured")
	public String getSecuredResource() {
		return "SecuredResource from SecuredServer";
	}

}
