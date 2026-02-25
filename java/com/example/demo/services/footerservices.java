package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.demo.models.footer;
import com.example.demo.repositoty.footerrepository;


@Service
public class footerservices {
	@Autowired
	footerrepository repof;
	public String adddataf(footer f) {
		repof.save(f);
		return "data added successfully";
	}
	public List<footer>getallf(){
		return repof.findAll();
	}

}
