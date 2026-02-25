package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.sec3;
import com.example.demo.repositoty.sec3repository;

@Service
public class sec3services {
	@Autowired
	sec3repository repo3;
	public String adddata(sec3 s3) {
		repo3.save(s3);
		return "data added successfully";
	}
	public List<sec3>getall3() {
		return repo3.findAll();
	}

}
