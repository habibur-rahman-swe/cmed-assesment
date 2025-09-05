package com.cdme.pres.app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.cdme.pres.app.model.User;
import com.cdme.pres.app.repository.UserRepository;

@SpringBootApplication
public class PrescriptionApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrescriptionApplication.class, args);
	}

	@Bean
    CommandLineRunner run(UserRepository userRepository) {
        return args -> {
            if (userRepository.findByUsername("doctor").isEmpty()) {
                BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
                userRepository.save(new User("doctor", encoder.encode("password")));
            }
        };
    }
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
	
}
