package com.example.technicalspringboot.security;

import com.example.technicalspringboot.repository.TaskRepository;
import com.example.technicalspringboot.service.TaskService;
import com.example.technicalspringboot.service.UserService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class TaskConfig {

    @Bean
    public TaskService bean(final TaskRepository taskRepository, final UserService userService) throws Exception {
        return new TaskService(taskRepository, userService);
    }
}
