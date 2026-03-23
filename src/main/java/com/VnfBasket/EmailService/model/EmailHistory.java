package com.VnfBasket.EmailService.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Builder
public class EmailHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long EmailHistoryId;

    @Column(unique = true, nullable = false)
    private String requestId;

    @Column(name = "recipient_email", nullable = false)
    private String to;

    @Column(name = "template_code", nullable = false)
    private String templateCode;

    private String subject;

    private String body;

    @Column(nullable = false)
    private String status; // e.g. SENT, FAILED

    @Column(nullable = false)
    private LocalDateTime sentAt;

    @Column
    private String correlationId; // e.g. orderId or any other identifier for tracing
}
