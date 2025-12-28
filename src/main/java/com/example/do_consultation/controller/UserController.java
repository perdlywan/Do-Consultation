package com.example.do_consultation.controller;

import com.example.do_consultation.dto.request.LoginRequestDTO;
import com.example.do_consultation.dto.request.UserRegisterRequestDTO;
import com.example.do_consultation.service.LoginService;
import com.example.do_consultation.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private final LoginService loginService;

    @PostMapping("/register")
    public void register(@RequestBody UserRegisterRequestDTO request){
        userService.registerUser(request);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO request) {

        String token = loginService.login(request);

        return ResponseEntity.ok(Map.of(
                "token", token,
                "type", "Bearer"
        ));
    }
}
