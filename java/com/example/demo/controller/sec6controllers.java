package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.sec6;
import com.example.demo.services.sec6services;
@RestController
@RequestMapping("api/v1")

public class sec6controllers {
	@Autowired
	sec6services service6;
	@PostMapping("/add6")
	public String adddata6(@RequestBody sec6 s6) {
		return service6.adddata6(s6);
	}
	@GetMapping("/getall6")
	public List<sec6>getall6(){
		return service6.getall6();
	}
}
