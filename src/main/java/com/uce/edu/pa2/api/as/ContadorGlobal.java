package com.uce.edu.pa2.api.as;
import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class ContadorGlobal {
    private int contadorTareas = 0;

    public ContadorGlobal() {
        System.out.println("Creando Contador Global...");
        System.out.println("------------------------------------");
    }
    public void incrementar() {
        contadorTareas++;
    }

    public int getTotalTareasProcesadas() {
        return contadorTareas;
    }
}



