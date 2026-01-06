package com.jsp.e_commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.e_commerce.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
	boolean existsByEmail(String adminEmail);
}
