package com.sagar.SecurityProject1.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.Filter;

@Configuration
public class SecurityConfig {
	@Autowired
	private UserDetailsService userDetailsService;
	@Autowired
	private JwtFilter jwtFilter;
	
	
    @Bean	
	public SecurityFilterChain securityFilterchain(HttpSecurity http) throws Exception {
//		http.httpBasic(Customizer.withDefaults());
    	http.csrf(csrf -> csrf.disable());
    	/*
    	 
  REST API  → csrf.disable() 
  Web App   → csrf enable rakho (default) 
  JWT use kar rahe ho → csrf.disable() 
  Real life example:

Tum apne bank me logged in ho (browser me)
Ek hacker ki website kholi tumne accidentally
Us website ne secretly tumhare bank ke naam pe request bhej di — "Transfer ₹10,000 to hacker"
Bank ne socha — "Cookie toh sagar ki hai, valid request hai" — aur transfer kar diya ✅❌

Ye hai CSRF attack — doosri website tumhare naam pe request bhej rahi hai tumhare bina jaane
    	 */
       	http.authorizeHttpRequests(authorizeHttp -> authorizeHttp
    	        .requestMatchers("/add-user","/login").permitAll()
    	        .anyRequest().authenticated());// anytype of request this /add-user end pint acces without authantion
    			http.httpBasic(Customizer.withDefaults());//Ye line Spring Security ko bolta hai ki "Basic Authentication" use karo.
	
		http.sessionManagement(Session->Session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class);
		return http.build();
}
@Bean
public AuthenticationProvider authProvider() {
	DaoAuthenticationProvider daoProvider= new DaoAuthenticationProvider();
	daoProvider.setUserDetailsService(userDetailsService);//we automaticaly collect data  all user name and password from database 
//daoProvider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());//"the default Spring Security password required off
daoProvider.setPasswordEncoder(new BCryptPasswordEncoder(12));
	return daoProvider;
	
	
}



@Bean
public AuthenticationManager authenticationManager(AuthenticationConfiguration config ) throws Exception {
	return config.getAuthenticationManager();
	
	
}
}
