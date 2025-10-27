package com.nandan.restcontroller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestController {

	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		String msg="Welcome to my REST API..!!!";
		return msg;
	}
	
	@GetMapping("/greet")
	public String GreetMsg() {
		return "Good afternoon..!!";
	}
	
	@PostMapping("/save")
	public ResponseEntity<String> saveMsg() {
		String responsebody = "Msg saved successfully";
		return new ResponseEntity<String>(responsebody, HttpStatus.CREATED);
	}
	
	@PostMapping("/saveAll")
	public ResponseEntity<String> saveAll(){
		
		String response = "All Data Saved Successfully";
		
		return new ResponseEntity<String>(response, HttpStatus.ACCEPTED);
		
	}
}
