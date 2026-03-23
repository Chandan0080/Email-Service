package com.VnfBasket.EmailService.controller;

import com.VnfBasket.EmailService.dto.SendEmailRequestDTO;
import com.VnfBasket.EmailService.serviceImpl.EmailServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {

    @Autowired
    private EmailServiceImpl emailService;


    @PostMapping("/send-email")
    public ResponseEntity<?> sendEmail(@RequestBody SendEmailRequestDTO email) {
        emailService.sendEmail(email);
        return ResponseEntity.ok("Email sent successfully");
    }
}
