package com.klef.fsad.micro.controller;

import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.micro.client.WelcomeFeignClient;

@RestController
public class GreetController {
	
//	@Autowired
	private WelcomeFeignClient welcomeFeignClient;
	
	

	public GreetController(WelcomeFeignClient welcomeFeignClient) {
		super();
		this.welcomeFeignClient = welcomeFeignClient;
	}

}
