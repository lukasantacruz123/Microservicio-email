package com.example.Entidad;

import java.util.List;
import lombok.Data;

@Data
public class Email {
    private String destinatario;
    private String pelicula;
    private String fecha;
    private String hora;
    private List<String> butacas;
    private double monto;
}
