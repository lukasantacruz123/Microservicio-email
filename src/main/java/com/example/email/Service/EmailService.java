package com.example.email.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.example.Entidad.Email;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarCorreoConfirmacion(Email request) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(request.getDestinatario());
        mensaje.setSubject("🎬 Confirmación de compra - Cine App");

        String cuerpo = String.format("""
            ¡Gracias por tu compra! 🍿

            🎥 Película: %s
            📅 Fecha: %s
            🕒 Hora: %s
            💺 Butacas: %s
            💰 Monto total: $%.2f

            Te esperamos en nuestra sala. ¡Disfrutá la función!
            """,
            request.getPelicula(),
            request.getFecha(),
            request.getHora(),
            String.join(", ", request.getButacas()),
            request.getMonto()
        );

        mensaje.setText(cuerpo);
        mensaje.setFrom("migliofranco51@gmail.com"); // Correo emisor configurado en application.properties
        mailSender.send(mensaje);
    }
}
