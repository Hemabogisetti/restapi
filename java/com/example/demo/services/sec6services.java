package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.sec6;
import com.example.demo.repositoty.sec6repository;

@Service
public class sec6services {
	@Autowired
	sec6repository repo6;
	public String adddata6(sec6 s6) {
		repo6.save(s6);
		return "data added successfully";
		
	}
	public List<sec6>getall6(){
		return repo6.findAll();
	}

}
