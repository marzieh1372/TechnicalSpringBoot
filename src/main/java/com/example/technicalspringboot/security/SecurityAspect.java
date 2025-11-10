package com.example.technicalspringboot.security;

import com.example.technicalspringboot.entity.Role;
import com.example.technicalspringboot.entity.Task;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import org.springframework.stereotype.Component;


@Aspect
@Component
public class SecurityAspect {

    @Around("execution(* com.example.technicalspringboot.repository.TaskRepository.save(..))")
    public Object neverDoneForAdmins(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();

        if(args.length > 0 && args[0] instanceof Task) {
            preventDoneForAdmins((Task)args[0]);
        }

        return joinPoint.proceed(args);

    }

    private void preventDoneForAdmins(final Task task) {
        if(task.getOwner().getRoles().contains(Role.ROLE_ADMIN) || !task.getDescription().startsWith("[Internal Use]")) {
            task.setDescription("[Internal Use] " + task.getDescription());
        }
    }
}
