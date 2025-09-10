package com.sample.jdbc.demo_jdbc_app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.sample.jdbc.demo_jdbc_app.models.User;
import com.sample.jdbc.demo_jdbc_app.repository.UserRepository;

@SpringBootApplication
public class DemoJdbcAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoJdbcAppApplication.class, args);
	}

	@Bean
	CommandLineRunner runner(UserRepository repo, PasswordEncoder encoder) {
		return args->{
			if(repo.findByUsername("admin").isEmpty()){
				User user = new User();
				user.setUsername("admin");
				user.setPassword(encoder.encode("Admin@123"));
				user.setRole("ADMIN");
				repo.save(user);
			}
		};
	}
}
