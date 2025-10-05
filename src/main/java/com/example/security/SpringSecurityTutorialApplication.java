package com.example.security;

import com.example.security.model.AppUser;
import com.example.security.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@SpringBootApplication
public class SpringSecurityTutorialApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityTutorialApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(UserRepository repo, PasswordEncoder encoder) {
		return args -> {
			if(repo.count() == 0) {
				repo.save(AppUser.builder()
						.username("admin")
						.password(encoder.encode("admin123"))
						.roles(List.of(new SimpleGrantedAuthority("ROLE_ADMIN")))
						.build());

				repo.save(AppUser.builder()
						.username("user")
						.password(encoder.encode("user123"))
						.build());
			}
		};
	}

}
