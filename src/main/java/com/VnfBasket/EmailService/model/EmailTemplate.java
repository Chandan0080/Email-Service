package com.VnfBasket.EmailService.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class EmailTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long EmailTemplateId;

    @Column(name = "template_code", nullable = false, unique = true)
    private String templateCode;

    @Column(nullable = false)
    private String subject;

    @Lob
    @Column(nullable = false)
    private String body;
}
