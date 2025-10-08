package com.example.feemanagementsystem.controller;


import com.example.feemanagementsystem.dto.response.ResponseDto;
import com.example.feemanagementsystem.jwt.CustomUserDetail;
import com.example.feemanagementsystem.jwt.JwtUtil;
import com.example.feemanagementsystem.jwt.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
@RestController
@RequestMapping("/auth")
public class LoginController {
    @Autowired
   private JwtUtil jwtUtil;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/generated-token")
    public ResponseEntity<ResponseDto> generateTokenForAccess(@RequestParam String username, @RequestParam String password){
           ResponseDto responseDto=new ResponseDto();
           HashMap<String, Object>metaDeta=new HashMap<>();
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username,password));
          CustomUserDetail customUserDetail= (CustomUserDetail) customUserDetailsService.loadUserByUsername(username);
            String role = customUserDetail.getAuthorities().stream()
                    .findFirst()              // get first authority
                    .map(auth -> auth.getAuthority()) // extract role name
                    .orElse("");              // fallback if no role
          String token= jwtUtil.generateToken(username,role);
            metaDeta.put("Token",token);
            metaDeta.put("role",role);
            responseDto.setError(false);
            responseDto.setMeta(metaDeta);
            responseDto.setMessage("Generate token succesfully");
            return new ResponseEntity<>(responseDto, HttpStatus.OK);
        }
        catch (Exception e){
            responseDto.setError(true);
            responseDto.setMessage("invalid username & password ");
            responseDto.setMeta(metaDeta);
            return new ResponseEntity<>(responseDto,HttpStatus.BAD_REQUEST);
        }
    }
}
