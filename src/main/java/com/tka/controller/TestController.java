package com.tka.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	// http://localhost:8080/add
	@RequestMapping("/add")
	public int addition() {
		return 5 + 5;
	}

	@PostMapping("/add-user")
	public String addUser(@RequestBody Object object) { //@RequestBody to receive data
		System.out.println(object);
		return "User Added";

	}
	@GetMapping("/get-username/{username}")
	public String getUserByUserName(@PathVariable String username) {
		return username;
	}

	@DeleteMapping("/delete-user")
	public String deleteUser(@RequestParam int id) {
		return "User Deleted whose id = " + id;
	}
}
