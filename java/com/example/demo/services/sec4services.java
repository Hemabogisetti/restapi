package com.example.demo.services;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.sec4;
import com.example.demo.repositoty.sec4repository;

@Service
public class sec4services {
	@Autowired
	sec4repository repo4;
	public String adddata4(sec4 s4) {
		 repo4.save(s4);
		return "data added sucessfully";
	}
	public List<sec4>getall4(){
		return repo4.findAll();
	}
	}

