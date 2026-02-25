package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.banner;
import com.example.demo.repositoty.bannerrepository;

@Service
public class bannerservices {
	@Autowired
	bannerrepository repob;
	public String adddata2(banner b) {
		repob.save(b);
		return"data added";
	}
	public List<banner>getall2(){
		return repob.findAll();
	}
}
