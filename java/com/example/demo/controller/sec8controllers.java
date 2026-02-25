package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.sec8;
import com.example.demo.services.sec8services;
@RestController
@RequestMapping("/api/v1")

public class sec8controllers {
	@Autowired
	sec8services services8;
	@PostMapping("/add8")
	public String add8(@RequestBody sec8 s8) {
		return services8.add8(s8);
	}
	@GetMapping("/getall8")
	public List<sec8> getall8() {
	return services8.getall8();

}
}