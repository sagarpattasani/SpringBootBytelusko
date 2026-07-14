package com.sagar.SecurityProject1.config;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class SecurityConfig {
	@Autowired
	private UserDetailsService userDetailsService;
	
    @Bean	
	public SecurityFilterChain securityFilterchain(HttpSecurity http) throws Exception {
		
//		http.httpBasic(Customizer.withDefaults());
    	
//    	http.authorizeHttpRequests(authorizeHttp -> authorizeHttp
//    	        .requestMatchers("/add-user").permitAll()
//    	        .anyRequest().authenticated());
    			http.httpBasic(Customizer.withDefaults());
		http.sessionManagement(Session->Session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		return http.build();

}
//
//public UserDetailsService userDetails() {
//	UserDetails admin=User.withDefaultPasswordEncoder()
//			
//			.username("sagar")
//			.password("sagar2")
//			.roles("ADMIN")
//			.build();
//	
//	
//UserDetails user=User.withDefaultPasswordEncoder()
//			
//			.username("alok")
//			.password("alok2")
//			.roles("USER")
//			.build();
//	
//return new InMemoryUserDetailsManager(user,admin);
//
//
//}


@Bean
public AuthenticationProvider authProvider() {
	DaoAuthenticationProvider daoProvider= new DaoAuthenticationProvider();
	daoProvider.setUserDetailsService(userDetailsService);//we automaticaly collect data  all user name and password from database 
daoProvider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());//"the default Spring Security password required off
//	daoProvider.setPasswordEncoder(new BCryptPasswordEncoder(12));
	return daoProvider;
	
	
}

}
