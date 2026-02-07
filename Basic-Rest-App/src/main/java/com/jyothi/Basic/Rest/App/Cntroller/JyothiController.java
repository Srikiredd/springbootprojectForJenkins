package com.jyothi.Basic.Rest.App.Cntroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.jyothi.Basic.Rest.App.service.IGreetingService;

@Controller
public class JyothiController {

	@Autowired
	private IGreetingService service;
	
	
	@GetMapping("/greet1")
	@ResponseBody
	public String response(){
		String status=service.Generategreeting();
		return status;
			
	}
	@GetMapping("/greet2")
	@ResponseBody
	public ResponseEntity<String> response2(){
		String response =service.Generategreeting();
		return new ResponseEntity<String>(response,HttpStatus.OK);
	}
}
