package com.sagar.SecurityProject1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.sagar.SecurityProject1.entity.Users;
import com.sagar.SecurityProject1.repo.IuserRepo;
@Service
public class MyUserDetailsService implements UserDetailsService {

	@Autowired
 private IuserRepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		 Users users = repo.findByName(username);
		
				
				
				if(users==null) {
					throw new UsernameNotFoundException("user not found 404");
					
					
				}
		return new UserPrincipal(users);
// its return type is UserDetails so it is a interface so we cant return it so UserPrincipal implement
//the UserDetails and we create UserPrincipal constructor which we pass the Users and return it 
		
	}

}
