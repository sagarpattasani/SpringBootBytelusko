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
	//enables HTTP Basic Authentication using Spring Security's default settings. we can acces it though postman or any other tools
		http.httpBasic(Customizer.withDefaults());
/*       Every request must provide its own authentication 
		 Makes the application stateless.
		 Spring Security will not create or use HTTP sessions.
		 
 */
		http.sessionManagement(Session->Session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
/*      Builds and returns the SecurityFilterChain.
		 Applies all the configured security settings to the application.
		 
 */
		return http.build();
	}

public UserDetailsService userDetails() { 
	// Spring Security validates login credentials using these users.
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
