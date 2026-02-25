package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.sec8;
import com.example.demo.repositoty.sec8repository;

@Service
public class sec8services {
	@Autowired
	sec8repository repo8;
	public String add8(sec8 s8) {
		repo8.save(s8);
		return "data added sucessfully";
	}
	public List<sec8>getall8(){
		return repo8.findAll();
	}

}
