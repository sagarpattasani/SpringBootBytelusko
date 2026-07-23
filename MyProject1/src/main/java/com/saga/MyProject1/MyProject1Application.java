package com.saga.MyProject1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.saga.MyProject1.model.User;
import com.saga.MyProject1.repository.UserRepository;

@SpringBootApplication
public class MyProject1Application {

	public static void main(String[] args) {
		SpringApplication.run(MyProject1Application.class, args);
	}
		
		
		 @Bean
		    public CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder encoder) {
		        return args -> {
		            if (userRepository.findByUsername("admin").isEmpty()) {
		            	userRepository.save(new User("admin", encoder.encode("admin123"), "ADMIN"));
		            }
		        };
	}

}

