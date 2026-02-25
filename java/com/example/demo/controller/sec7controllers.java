package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.sec7;
import com.example.demo.services.sec7services;
@RestController
@RequestMapping("/api/v1")

public class sec7controllers {
	@Autowired
	sec7services service7;
	@PostMapping("/add7")
	public String adddata7(@RequestBody sec7 s7) {
		return service7.adddata7(s7);
		
	}
	@GetMapping("/getall7")
	public List<sec7>getall7(){
		return service7.getall7();
	}

}
