package com.sagar.SecurityProject1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sagar.SecurityProject1.entity.Users;
import com.sagar.SecurityProject1.repo.IuserRepo;

@Service
public class UserService {
	@Autowired
	private IuserRepo repo;
	
	
	public Users Usersregister(Users user) {
		return repo.save(user);
	}
	

}
