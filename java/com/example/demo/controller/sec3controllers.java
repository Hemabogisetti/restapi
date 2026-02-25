package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.sec3;
import com.example.demo.services.sec3services;
@RestController
@RequestMapping("/api/v1")
public class sec3controllers {
	
	@Autowired
	sec3services service3;
	@PostMapping("/add3")
	public String adddata3(@RequestBody sec3 s3) {
		return service3.adddata(s3);
	}
	@GetMapping("/getall3")
	public List<sec3>getall3(){
		return service3.getall3();
	}

}
