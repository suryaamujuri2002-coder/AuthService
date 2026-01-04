package com.auth.auth.controller;


import com.auth.auth.dto.UserLoginRequest;
import com.auth.auth.dto.UserLoginResponse;
import com.auth.auth.dto.UserRegisterRequest;
import com.auth.auth.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<UserLoginResponse> login(@RequestBody UserLoginRequest request){
        UserLoginResponse response=authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegisterRequest request){

        authService.registerUser(request);
        return ResponseEntity.ok("Registered");
    }


}
