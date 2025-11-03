package com.example.email.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

import com.example.Entidad.Email;
import com.example.email.Dto.EmailDTO;

@CrossOrigin(origins = "http://localhost:4200")  // permite Angular
@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private JavaMailSender mailSender;

    @PostMapping("/enviar-confirmacion")
    public ResponseEntity<String> enviarCorreo(@RequestBody EmailDTO emailDTO) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();
            mensaje.setTo(emailDTO.getDestinatario());
            mensaje.setSubject(emailDTO.getAsunto());
            mensaje.setText(emailDTO.getMensaje());

            mailSender.send(mensaje);
            return ResponseEntity.ok("Correo enviado correctamente a " + emailDTO.getDestinatario());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Error al enviar correo: " + e.getMessage());
        }
    }
}