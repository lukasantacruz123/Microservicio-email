package com.example.email.Dto;

import lombok.Data;

@Data
public class EmailDTO {
    private String destinatario; // a quién se envía
    private String asunto;
    private String mensaje;
}