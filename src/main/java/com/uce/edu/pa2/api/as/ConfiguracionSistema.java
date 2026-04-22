package com.uce.edu.pa2.api.as;
import java.time.LocalDateTime;

import jakarta.inject.Singleton;

@Singleton
public class ConfiguracionSistema {
    private final String  nombreApp = " App Mobiliaria - Andy ";
    private final LocalDateTime horaInicio;

    public ConfiguracionSistema(){
        this.horaInicio =LocalDateTime.now();
        System.out.println("Iniciando Configuracion....");
    }

    public String getNombreApp() {
        return nombreApp;
    }
        public LocalDateTime getHoraInicio() {
        return horaInicio;
    }
    
    


    
    
}
