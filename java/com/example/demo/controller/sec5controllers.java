package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.sec5;
import com.example.demo.services.sec5services;
@RestController
@RequestMapping("/api/v1")
public class sec5controllers {
	@Autowired
	sec5services service5;
	@PostMapping("/add5")
	public String adddata5(@RequestBody sec5 s5) {
		return service5.adddata5(s5);
		
	}
	@GetMapping("/getall5")
	public List<sec5> getall5(){
		return service5.getall5();
	}
	

}
