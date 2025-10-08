package com.example.feemanagementsystem.helper;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;
@Component
public class EmailSender {
    @Value("${spring.mail.username}")
    private String mailId;
    @Autowired
    private JavaMailSender javaMailSender;
    public void sendEmail(String to,String body,String subject){
        SimpleMailMessage message=new SimpleMailMessage();
        message.setFrom(mailId);
        message.setSubject(subject);
        message.setTo(to);
        message.setText(body);
        javaMailSender.send(message);
        System.out.println("sent email");
    }
}

