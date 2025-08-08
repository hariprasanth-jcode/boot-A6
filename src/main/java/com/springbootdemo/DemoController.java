package com.springbootdemo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class DemoController {

	@PostMapping("/a")
	public String getHi() {
		return "hello";
	}
	
	@PostMapping("/b") 
	public String m1(@RequestParam String name) {
		return name;
	}
}

