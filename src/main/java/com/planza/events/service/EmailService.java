package com.planza.events.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.mail.javamail.MimeMessageHelper;

import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;

import jakarta.mail.internet.MimeMessage;

@Service

public class EmailService 

{

	@Autowired

	private JavaMailSender mailSender;

	public String sendEmail(String to, String subject, String body)

	{

//		SimpleMailMessage message=new SimpleMailMessage();

//        message.setFrom("express2gk@gmail.com");

//        message.setTo(to);

//        message.setSubject(subject);

//        message.setText(body);

//        mailSender.send(message);

		try {

			MimeMessage message=mailSender.createMimeMessage();

			MimeMessageHelper helper =new MimeMessageHelper(message, true);
		
			helper.setFrom("sidrallaya.com");

			helper.setTo(to); //setBcc or setCc

			helper.setSubject(subject);

			helper.setText(body, true);
			
			mailSender.send(message);

			return "Email sent successfully to " + to;	

		} catch (MessagingException e) {

			// TODO Auto-generated catch block

			e.printStackTrace();

			return "Error sending email: " + e.getMessage();

		}

	}

}