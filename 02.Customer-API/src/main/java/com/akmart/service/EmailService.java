package com.akmart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import lombok.SneakyThrows;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender mailSender;
	
	@SneakyThrows
	public boolean sendEmail(String to, String subject, String body) {
		MimeMessage mimeMessage = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
		helper.setTo(to);
		helper.setSubject(subject);
		helper.setText(body, false);
		try {
			mailSender.send(mimeMessage);
			return true;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
}
