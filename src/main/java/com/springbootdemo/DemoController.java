package com.springbootdemo;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Hariprasanth 
 * To Create a Rest API
 * 
 */

@RestController
/**
 * @RestController is used  send the data from Client to Controller
 * 
 */
public class DemoController {

	@PostMapping("/a")
	public String getHi() {
		return "hello";
	}
	
	@PostMapping("/b") 
	public String m1(@RequestParam String name) {
		return name;
	}
	
	@PostMapping("/create")
	public String createEmployee(@RequestBody Employee e) {
		System.out.println(e.getId()+" "+e.getName()+" "+e.getSalary());
		System.out.println(e.getProject());
		System.out.println(e.getSkills());
		return e.getId()+" "+e.getName()+" "+e.getSalary();
	}
	
	@PostMapping("/mobile")
	public String createMobile(@RequestBody Mobile m) {
		System.out.println(m.getApp());
		
		return m.getBrand();
	}
	
	
}


