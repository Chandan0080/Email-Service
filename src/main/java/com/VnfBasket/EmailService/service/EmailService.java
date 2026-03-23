package com.VnfBasket.EmailService.service;

import com.VnfBasket.EmailService.dto.SendEmailRequestDTO;

public interface EmailService {

    void sendEmail(SendEmailRequestDTO emailRequest);
}
