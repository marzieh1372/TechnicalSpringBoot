package com.example.technicalspringboot.security;

import com.example.technicalspringboot.repository.UserRepository;
import com.example.technicalspringboot.service.UserService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;


@Configuration
public class UserConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserService bean(final UserRepository userRepository, final PasswordEncoder passwordEncoder) throws Exception {
        return new UserService(userRepository, passwordEncoder);
    }
}
