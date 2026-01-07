package com.example.do_consultation.service;

import com.example.do_consultation.dto.request.UserLoginRequestDTO;
import com.example.do_consultation.dto.request.UserRegisterRequestDTO;
import com.example.do_consultation.entity.User;
import com.example.do_consultation.enums.Role;
import com.example.do_consultation.repository.UserRepository;
import com.example.do_consultation.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;

    public void register(UserRegisterRequestDTO request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setRole(Role.USER);
        userRepository.save(user);
    }

    public String login(UserLoginRequestDTO request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Username atau password salah!"));

        if (!encoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Username atau password salah!");
        }

        return jwtUtil.generateToken(request.getUsername());
    }
}
