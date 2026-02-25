package com.example.demo.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.sec4;
import com.example.demo.services.sec4services;
@RestController
@RequestMapping("/api/v1")

public class sec4controllers {
	@Autowired
	  sec4services service4;
	@PostMapping("/add4")
	public String adddata4(@RequestBody sec4 s4) {
		return service4.adddata4(s4);
	}
	@GetMapping("/getall4")
	public List<sec4>getall4(){
		return service4.getall4();
	}
		}

