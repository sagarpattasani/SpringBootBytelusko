package com.sagar.SecurityProject1.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sagar.SecurityProject1.entity.Users;

public interface IuserRepo extends JpaRepository<Users, String>{
	Users findByName(String username);
	

}
