package com.example.feemanagementsystem.service;

import java.util.Optional;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.feemanagementsystem.entity.Users;
import com.example.feemanagementsystem.exception.AppException;
import com.example.feemanagementsystem.helper.HelperMethod;
import com.example.feemanagementsystem.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;


@Service
public class OtpServiceImpl  implements OtpServiceInter{
	
	
	Logger logger=LoggerFactory.getLogger(OtpServiceImpl.class);
  @Autowired
  private HelperMethod helperMethod;
	@Autowired
	private RedisTemplate<String,String>redisTemplate;
  @Value("${otp.expiry.minutes}")
	private int time;
  @Autowired 
  private UserRepository userRepo;
	@Override
	public ResponseEntity<String> generateOtp(String email) {
		 
		    Optional<Users>optionalDetails=userRepo.findByEmail(email);
		    
		    if(!optionalDetails.isPresent()) {
		    	throw new AppException("no email found ",HttpStatus.NOT_FOUND,email);
		    }
		    //generate otp 
		    String otp=String.valueOf(100000+new Random().nextInt(0,900000));
		    redisTemplate.opsForValue().set(email, otp,time,TimeUnit.MINUTES);
		    helperMethod.sentOtp(email, otp); 
		    logger.info(otp);
		    return new ResponseEntity<>("sent otp successfully ",HttpStatus.OK);
	}
	
	
	public ResponseEntity<String> verifyOtp(String email,String otp){
		
		
		String val=redisTemplate.opsForValue().get(email);
		
		if(val==null) {
			throw new AppException("Expired Otp",HttpStatus.BAD_REQUEST);
		}
		if(!val.equals(otp)) {
			throw new AppException("not match otp ",HttpStatus.BAD_REQUEST);
		}
		
		logger.info("otp  {}",val);
		redisTemplate.delete(email);
		return new ResponseEntity<>("valid otp ",HttpStatus.OK);
		
	
	}
}
