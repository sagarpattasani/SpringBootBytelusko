package com.sagar.SecurityProject1.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.websocket.Session;

@Configuration
public class SecurityConfig {
	
@Bean	
	public SecurityFilterChain securityFilterchain(HttpSecurity http) {
		
		http.httpBasic(Customizer.withDefaults());
		http.sessionManagement(Session->Session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		return http.build();
	}

public UserDetailsService userDetails() {
	UserDetails admin=User.withDefaultPasswordEncoder()
			
			.username("sagar")
			.password("sagar2")
			.roles("ADMIN")
			.build();
	
	
UserDetails user=User.withDefaultPasswordEncoder()
			
			.username("alok")
			.password("alok2")
			.roles("USER")
			.build();
	
return new InMemoryUserDetailsManager(user,admin);


}

}
