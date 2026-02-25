package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.sec5;
import com.example.demo.repositoty.sec5repository;

@Service
public class sec5services {
	@Autowired
	sec5repository repo5;
	public String adddata5(sec5 s5) {
		repo5.save(s5);
		return "data added sucessfully";
		
	}
	public List<sec5>getall5(){
		return repo5.findAll();
	}
	

}
