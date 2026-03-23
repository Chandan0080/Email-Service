package com.VnfBasket.EmailService.serviceImpl;

import com.VnfBasket.EmailService.dao.EmailHistoryRepo;
import com.VnfBasket.EmailService.dto.SendEmailRequestDTO;
import com.VnfBasket.EmailService.model.EmailHistory;
import com.VnfBasket.EmailService.service.EmailService;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.io.IOException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {


    private final SpringTemplateEngine templateEngine;
    private final EmailHistoryRepo emailHistoryRepository;

    @Value("${sendgrid.api-key}")
    private String sendGridApiKey;

    @Value("${sendgrid.from-email}")
    private String fromEmail;

    @Override
    public void sendEmail(SendEmailRequestDTO request) {
        String subject = getSubject(request.getTemplateCode());

        Context context = new Context();
        context.setVariables(request.getVariables());

        String htmlBody = templateEngine.process(request.getTemplateCode(), context);

        EmailHistory history = EmailHistory.builder()
                .requestId(request.getRequestId())
                .correlationId(request.getCorrelationId())
                .to(request.getTo())
                .templateCode(request.getTemplateCode())
                .subject(subject)
                .body(htmlBody)
                .status("CREATED")
                .sentAt(LocalDateTime.now())
                .build();

        emailHistoryRepository.save(history);

        try {
            Email from = new Email(fromEmail);
            Email to = new Email(request.getTo());
            Content content = new Content("text/html", htmlBody);
            Mail mail = new Mail(from, subject, to, content);

            SendGrid sendGrid = new SendGrid(sendGridApiKey);
            Request sendGridRequest = new Request();

            sendGridRequest.setMethod(Method.POST);
            sendGridRequest.setEndpoint("mail/send");
            sendGridRequest.setBody(mail.build());

            Response response = sendGrid.api(sendGridRequest);

            if (response.getStatusCode() >= 200 && response.getStatusCode() < 300) {
                history.setStatus("SENT");
                history.setSentAt(LocalDateTime.now());
            } else {
                history.setStatus("FAILED");
            }

            emailHistoryRepository.save(history);

            if (response.getStatusCode() < 200 || response.getStatusCode() >= 300) {
                throw new RuntimeException("SendGrid email send failed: " + response.getBody());
            }

        } catch (IOException e) {
            history.setStatus("FAILED");
            emailHistoryRepository.save(history);
            throw new RuntimeException("Failed to send email using SendGrid", e);
        }
    }

    private String getSubject(String templateCode) {
        return switch (templateCode) {
            case "user-registration" -> "Welcome to VnFBasket!";
            case "order-confirmation" -> "Your Order Has Been Confirmed";
            case "payment-successful" -> "Payment Successful";
            default -> throw new IllegalArgumentException("Invalid template code: " + templateCode);
        };
    }
}
