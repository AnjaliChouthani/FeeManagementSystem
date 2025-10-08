package com.example.feemanagementsystem.controller;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.feemanagementsystem.config.SecurityConfig;
import com.example.feemanagementsystem.dto.request.ForgotPasswordDto;
import com.example.feemanagementsystem.dto.response.ResponseDto;
import com.example.feemanagementsystem.entity.Users;
import com.example.feemanagementsystem.exception.AppException;
import com.example.feemanagementsystem.helper.HelperMethod;
import com.example.feemanagementsystem.repository.UserRepository;

@RestController
@RequestMapping("/password-controller")
public class ForgotPasswordController {
	    @Autowired
	     private UserRepository userRepo;
	    
	    @Autowired
	    private HelperMethod helperMethod;
	    @Autowired
	    private SecurityConfig config;
	    
	     Logger logger=LoggerFactory.getLogger(ForgotPasswordController.class);
      @PostMapping("/createPassword")
	public ResponseEntity<ResponseDto> forgotPasswordMethod(@RequestBody ForgotPasswordDto Fpassword){
    	  
    	  //check email valid 
    	  //check createPass & confirmPassword
    	  //if match success msg 
		  
    	 Optional<Users>optionalUser= userRepo.findByEmail(Fpassword.getEmail());
    	 if(!optionalUser.isPresent()) {
    		 throw new AppException("not found any user with emaik",HttpStatus.NOT_FOUND,Fpassword.getEmail());
    	 }
    	 
    	if(!Fpassword.getCreatedPassword().equals(Fpassword.getConfirmPassword())){
    		throw new AppException("Incorrect password !",HttpStatus.BAD_REQUEST);
    	}
    	
    	Users userDetail=optionalUser.get();
    	//only set here 
    	userDetail.setPassword(config.passwordEncoder().encode(Fpassword.getConfirmPassword()));
    	userRepo.save(userDetail);
    	helperMethod.generateEmailStructure(userDetail, Fpassword.getConfirmPassword());
    	logger.info("updated successfully ");	
    	
    	
    	ResponseDto responseDto=new ResponseDto();
    	responseDto.setError(false);
    	responseDto.setMessage("password updated successfully ");
    	responseDto.setMeta(null);
    	return new ResponseEntity(responseDto,HttpStatus.OK);
	}
	
}
