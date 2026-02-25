package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.sec7;
import com.example.demo.repositoty.sec7repository;

@Service
public class sec7services {
	@Autowired
	sec7repository repo7;
	public String adddata7(sec7 s7) {
		repo7.save(s7);
		return "data added sucessfully";
	}
	public List<sec7>getall7(){
		return repo7.findAll();
	}

}
