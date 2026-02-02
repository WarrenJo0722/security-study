package com.example.security_study.service;

import com.example.security_study.domain.Role;
import com.example.security_study.domain.User;
import com.example.security_study.dto.LoginRequest;
import com.example.security_study.dto.LoginResponse;
import com.example.security_study.dto.SignupRequest;
import com.example.security_study.repository.UserRepository;
import com.example.security_study.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;  // 추가!

    public User signup(SignupRequest request) {
        // 1. 중복 체크
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("이미 존재하는 사용자입니다");
        }

        // 2. User 생성
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole(Role.USER);

        // 3. 저장
        return userRepository.save(user);
    }

    public LoginResponse login(LoginRequest request) {
        // 1. 인증
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // 2. JWT 토큰 생성
        User user = userRepository.findByUsername(request.getUsername()).get();
        String token = jwtTokenProvider.createToken(
                user.getUsername(),
                user.getRole().name()
        );

        return new LoginResponse("로그인 성공", token);
    }

//    public LoginResponse login(LoginRequest request) {
//        // 1. 인증
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        request.getUsername(),
//                        request.getPassword()
//                )
//        );
//
//        // 2. 인증 성공
//        SecurityContextHolder.getContext()
//                .setAuthentication(authentication);
//
//        return new LoginResponse(
//                "로그인 성공",
//                request.getUsername()
//        );
//    }
}
