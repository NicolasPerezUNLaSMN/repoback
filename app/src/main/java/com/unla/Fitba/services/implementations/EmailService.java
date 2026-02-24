package com.unla.Fitba.services.implementations;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.unla.Fitba.services.IEmailService;

@Service
public class EmailService implements IEmailService{

	protected static final Logger logger = LogManager.getLogger(EmailService.class);
	
	@Autowired
	private JavaMailSender sender;

	@Override
	public boolean sendEmail(String message, String email, String subject)  {
		logger.info("Metodo: sendEmail - Ejecuta sendEmailTool para envio de mail: Email: {}", email.toString());
		return sendEmailTool(message,email, subject);
	}
	
	

	private boolean sendEmailTool(String textMessage, String email,String subject) {
		logger.info("Metodo: sendEmailTool - Envio de mail a: Email: {}", email.toString());
		boolean send = false;
		MimeMessage message = sender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message);		
		try {
			helper.setTo(email);
			helper.setText(textMessage, true);
			helper.setSubject(subject);
			
			sender.send(message);
			send = true;
			logger.info("Metodo: sendEmailTool - Mail enviado!");
		} catch (MessagingException e) {
			logger.error("Metodo: sendEmailTool - Hubo un error al enviar el mail: {}", e.getMessage());
		}
		return send;
	}
	
	
}
