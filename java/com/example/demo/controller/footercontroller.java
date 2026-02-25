package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.footer;
import com.example.demo.services.footerservices;

@RestController
@RequestMapping("/api/v1")
public class footercontroller {
	@Autowired
	footerservices servicef;
	@PostMapping("/addf")
	public String adddataf(@RequestBody footer f) {
		return servicef.adddataf(f);
	}
	@GetMapping("/getallf")
	public List<footer>getallf(){
		return servicef.getallf();
	}

}
