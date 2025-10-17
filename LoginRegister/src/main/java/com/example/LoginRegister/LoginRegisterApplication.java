package com.example.LoginRegister;

import com.example.LoginRegister.model.User;
import com.example.LoginRegister.model.Role;
import com.example.LoginRegister.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class LoginRegisterApplication {
	public static void main(String[] args) {
        SpringApplication.run(LoginRegisterApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UserRepository userRepo, PasswordEncoder encoder){
        return args -> {
            if(userRepo.findByUsername("admin").isEmpty()){
                User admin = new User("admin", encoder.encode("admin123"), Role.ROLE_ADMIN);
                userRepo.save(admin);
                System.out.println("Admin created: admin/admin123");
            }
        };
    }
}
