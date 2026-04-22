package com.uce.edu.pa2.api.as;
import java.time.LocalDateTime;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ImpSelectoTarea implements SelectorTarea {
    
    @Inject
    private ConfiguracionSistema sistema;
    @Inject
    private GeneradorIdTarea generadorId1; 

    @Inject
    private GeneradorIdTarea generadorId2; 

    @Inject
    private GeneradorIdTarea generadorId3; 

    @Override
    public void accion(Instrucciones  instruccion) {
        if (instruccion == Instrucciones.MANTENIMIENTO) {
            System.out.println("Realizando Mantenimiento...");
            System.out.println("Id Tarea Mantenimiento:" + generadorId1.getIdTransaccion());
            System.out.println("Informacion: " + sistema.getNombreApp()+" - Inicio de accion a las: " 
            +sistema.getHoraInicio());
        } else if(instruccion== Instrucciones.COPIA_SEGURIDAD){
            System.out.println("Realizando Copia Seguridad....");
            System.out.println("Id Tarea Copia Seguridad:" + generadorId2.getIdTransaccion());
            LocalDateTime nuevaHora = sistema.getHoraInicio().plusMinutes(16);
            System.out.println("Informacion: " + sistema.getNombreApp()+" - Inicio de accion a las: " 
            + nuevaHora);
        } else {
            System.out.println("Realizando Mantenimiento Preventivo....");
            System.out.println("Id Tarea Mantenimiento Preventivo:" + generadorId3.getIdTransaccion());
            LocalDateTime nuevaHora = sistema.getHoraInicio().plusMinutes(14);
            System.out.println("Informacion: " + sistema.getNombreApp()+" - Inicio de accion a las: " 
            + nuevaHora);
        }
    }
}
