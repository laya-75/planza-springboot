package com.planza.HelloController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloControllerClass {
	
@GetMapping("/MessageDetails")
public String m1() //business logic layer
{
	return "HelloLaya!";
}
}
// http://localhost:2911/MessageDetails