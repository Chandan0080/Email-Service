package com.VnfBasket.EmailService.dto;

import lombok.Data;

import java.util.Map;


@Data
public class SendEmailRequestDTO  {


    private String requestId;
    private String to;
    private String templateCode;
    private Map<String, Object> variables;
    private String correlationId;  // e.g. orderId

}
