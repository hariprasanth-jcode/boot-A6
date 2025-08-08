package com.springbootdemo;

import java.util.Map;

public class App {

	
	private String name;
	private String version;
	
	private Map<String,User> user;
	
	public Map<String, User> getUser() {
		return user;
	}
	public void setUser(Map<String, User> user) {
		this.user = user;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	@Override
	public String toString() {
		return "App [name=" + name + ", version=" + version + ", user=" + user + "]";
	}
	
	
	
	
	
	
}
