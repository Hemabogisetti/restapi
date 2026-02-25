package com.example.demo.repositoty;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.banner;

@Repository
public interface bannerrepository  extends JpaRepository<banner, Integer>{

}
