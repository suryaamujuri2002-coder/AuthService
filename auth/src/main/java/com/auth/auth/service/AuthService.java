package com.auth.auth.service;

import com.auth.auth.dto.UserDTO;
import com.auth.auth.dto.UserLoginRequest;
import com.auth.auth.dto.UserLoginResponse;
import com.auth.auth.dto.UserRegisterRequest;
import com.auth.auth.exception.ApiException;
import com.auth.auth.exception.ResourceNotFoundException;
import com.auth.auth.model.Roles;
import com.auth.auth.model.Users;
import com.auth.auth.repo.RoleRepo;
import com.auth.auth.repo.UserRepo;
import com.auth.auth.security.JwtService;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@Transactional
public class AuthService {


    private final UserRepo userRepo;
    private final ModelMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RoleRepo roleRepo;


    public AuthService(UserRepo userRepo, ModelMapper mapper, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService, RoleRepo roleRepo) {
        this.userRepo = userRepo;
        this.mapper = mapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.roleRepo = roleRepo;
    }




    public UserDTO registerUser(UserRegisterRequest request){
        if(userRepo.existsByEmail(request.getEmail())){
            throw new ApiException("Email already in Use");

        }
        Roles userRole = roleRepo.findByName("ROLE_USER")
                .orElseGet(()-> roleRepo.save(Roles.builder().name("ROLE_USER").build()));

        Users user = Users.builder()
                .username(request.getUserName())
                .email(request.getEmail())
                .password_hashed(passwordEncoder.encode(request.getPassword()))
                .roles(Set.of(userRole))
                .build();

      Users saveduser = userRepo.save(user);

        return mapper.map(saveduser,UserDTO.class);
    }


    public UserLoginResponse login(UserLoginRequest request){
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                request.getEmail(),request.getPassword())
        );
        Users user=userRepo.findByEmail(request.getEmail()).orElseThrow(() -> new ResourceNotFoundException("User not found with email"+request.getEmail()));

        String token = jwtService.generateToken(user.getEmail(),user.getUserid());
        UserDTO dto=mapper.map(user, UserDTO.class);
        return new UserLoginResponse(dto, token);
    }



    }

}