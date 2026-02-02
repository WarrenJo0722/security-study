package com.example.security_study.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping("/me")
    public String getCurrentUser(Authentication authentication) {
        String username = authentication.getName();
        return "현재 사용자: " + username;
    }

    @GetMapping("/me2")
    public String getCurrentUser2() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();
        return "현재 사용자: " + username;
    }

}