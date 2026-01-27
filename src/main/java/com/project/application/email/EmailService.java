package com.project.application.email;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;


@Service
public class EmailService {
    private final JavaMailSender javaMailSender;

    public EmailService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void sendEmail(final MailObject mailObject) {
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();

        simpleMailMessage.setSubject(mailObject.getSubject());
        simpleMailMessage.setText(mailObject.getMessage());
        simpleMailMessage.setTo(mailObject.getToAddress());



        javaMailSender.send(simpleMailMessage);
    }
}
