package itses.edu.mx.marg.metodosnumericos.dto.raices;

import lombok.Data;

@Data
public class Biseccion {
    private String funcion;
    private double xi; // Límite inferior
    private double xu; // Límite superior
    private double tolerancia; // Error esperado
    private int maxIteraciones;
}