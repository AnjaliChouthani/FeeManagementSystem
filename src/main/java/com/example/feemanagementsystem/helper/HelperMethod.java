package com.example.feemanagementsystem.helper;

import com.example.feemanagementsystem.entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class HelperMethod {

    @Autowired
    private EmailSender emailSender;


    public String generateUserName(String name){
        String username=name.toLowerCase().replace(" ","")+"_"+(int)(Math.random()*1000);
        return username;
    }

    public String generatePassword(){
        String password= UUID.randomUUID().toString().substring(1,8);
        return password;
    }

    public void generateEmailStructure(Users users,String password){
        String to=users.getEmail();
        String body="Hi "+users.getName()+"\n Login Details \n"+"username "+users.getUsername()+
                "\n"+"password "+password;
        String subject="welcome to lincpay !";
        emailSender.sendEmail(to,body,subject);
    }
    
    public void sentOtp(String email,String genOtp) {
    	String to=email;
    	String body="Dear, use this otp to forgot your password  "+genOtp;
    	String subject="Sent Otp";
    	emailSender.sendEmail(to, body, subject);
    }
}
