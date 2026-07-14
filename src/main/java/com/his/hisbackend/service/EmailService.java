package com.his.hisbackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    @Value("${spring.mail.username}")
    private String fromEmail;
    
    public void sendApprovalEmail(String parentName, String studentName, String toEmail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Application Approved - Hill Country International School");
        
        String emailBody = String.format(
            "Dear %s,\n\n" +
            "We are pleased to inform you that the application for %s has been APPROVED.\n\n" +
            "Please visit the School premises to complete the enrollment process and bring the following documents:\n" +
            "- Birth Certificate\n" +
            "- Previous School Records\n" +
            "- Parent/Guardian ID\n" +
            "- Medical Records\n" +
            "- Recent Photographs\n" +
            "- Application Fee Payment Receipt\n\n" +
            "If you have any questions, please contact our admissions office.\n\n" +
            "Congratulations!\n\n" +
            "Hill Country International School\n" +
            "Admissions Team",
            parentName, studentName
        );
        
        message.setText(emailBody);
        mailSender.send(message);
    }
    
    public void sendRejectionEmail(String parentName, String studentName, String toEmail, String reason) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Application Status Update - Hill Country International School");
        
        String emailBody = String.format(
            "Dear %s,\n\n" +
            "We regret to inform you that the application for %s has been REJECTED.\n\n" +
            "Reason: %s\n\n" +
            "If you wish to discuss this decision further, please contact our admissions office.\n\n" +
            "Thank you for your interest in Hill Country International School.\n\n" +
            "Admissions Team",
            parentName, studentName, reason
        );
        
        message.setText(emailBody);
        mailSender.send(message);
    }
    
    public void sendPendingEmail(String parentName, String studentName, String toEmail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Application Under Review - Hill Country International School");
        
        String emailBody = String.format(
            "Dear %s,\n\n" +
            "We have received the application for %s and it is currently under review.\n\n" +
            "Our admissions team will assess the application and you will be notified of the decision soon.\n\n" +
            "If you have any questions, please contact our admissions office.\n\n" +
            "Hill Country International School\n" +
            "Admissions Team",
            parentName, studentName
        );
        
        message.setText(emailBody);
        mailSender.send(message);
    }
}
