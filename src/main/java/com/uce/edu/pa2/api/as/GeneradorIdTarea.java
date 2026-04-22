package com.uce.edu.pa2.api.as;
import jakarta.enterprise.context.Dependent;
import java.util.UUID;

@Dependent
public class GeneradorIdTarea {
    private final String idTransaccion;

    public GeneradorIdTarea() {
        this.idTransaccion = UUID.randomUUID().toString().substring(0, 8);
        System.out.println(" Generando nuevo ID: " + idTransaccion);
    }

    public String getIdTransaccion() {
        return idTransaccion;
    }
}