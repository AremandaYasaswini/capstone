package com.klef.fsad.micro.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {

	@GetMapping("/welcome")
	@ResponseBody
	public String getWelcomeMsg()
	{
		return "message from welcome-service";
	}
}
