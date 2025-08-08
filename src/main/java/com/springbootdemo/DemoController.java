package com.springbootdemo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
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
	
	
	@GetMapping("/getemp")
	public Employee getEmployee() {
		Employee e=new Employee();
		e.setId(1);
		e.setName("Miller");
		e.setSalary(20000);
		e.setProject(List.of("HMS","CRM","Insurance"));
		Map<String,String> m=new HashMap();
		m.put("1","Java");
		m.put("2", "SpringBoot");
		m.put("3", "Git");
		m.put("4", "Hibernate-Jpa");
		e.setSkills(m);
		return e;
	}
	
	
}


