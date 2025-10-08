package com.example.feemanagementsystem.jwt;

import com.example.feemanagementsystem.entity.Users;
import com.example.feemanagementsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
@Autowired
    private UserRepository userRepository;

    //db s data load krwao
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user=  userRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("user not found exception"));
        return new CustomUserDetail(user);
    }
}
