package com.example.Smart_interview_app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

    
    @Service
public class EmailService {

@Autowired
JavaMailSender mailSender;

public void sendInterviewEmail(String email,String date,String time,String link){

SimpleMailMessage message=new SimpleMailMessage();

message.setTo(email);

message.setSubject("Interview Scheduled");

message.setText(
"Your interview is scheduled\n\n"+
"Date: "+date+
"\nTime: "+time+
"\nMeeting Link: "+link
);

mailSender.send(message);

}

}

