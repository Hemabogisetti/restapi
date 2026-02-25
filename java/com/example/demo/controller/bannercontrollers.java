package com.example.demo.controller;

import java.io.Serial;
import java.security.Provider.Service;
import java.util.List;

import org.hibernate.service.spi.ServiceBinding;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.banner;
import com.example.demo.services.bannerservices;
@RestController
@RequestMapping("/api/v1")
public class bannercontrollers {
	@Autowired
	bannerservices serviceb;
	@PostMapping("/add2")
	public String adddata2(@RequestBody banner b) {
		return serviceb.adddata2(b);
	}
	@GetMapping("/getall2")
	public List<banner> getall2(){
		return serviceb.getall2();
	}
	
	

}
