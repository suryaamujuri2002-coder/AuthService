package com.auth.auth.service.impl;

import com.auth.auth.model.Users;
import com.auth.auth.repo.UserRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepo repo;

    public MyUserDetailsService(UserRepo repo){
        this.repo=repo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        Users u =repo.findByUsername(email).orElseThrow(()-> new UsernameNotFoundException("User not found with email" + email));

        return new UserPrinciple(u);
    }
}
