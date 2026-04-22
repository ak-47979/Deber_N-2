package com.uce.edu.pa2.api.as;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped 
public class ProcesadorTareasController {

    @Inject
    private ConfiguracionSistema config; 

    @Inject
    private ContadorGlobal contador; 

    

    @Inject
    private ImpSelectoTarea selectoTarea;

    
    public void simularPeticionUsuario(Instrucciones nombreTarea) {
        System.out.println("--- Iniciando Petición ---");
        
        // 1. Singleton
        System.out.println("Inicio de Aplicacion: " + config.getHoraInicio());

        // 2. ApplicationScoped
        contador.incrementar();
        
        System.out.println("Total de tareas globales hasta ahora: " + contador.getTotalTareasProcesadas());

        // 3. Dependent
        selectoTarea.accion(nombreTarea);
        System.out.println("-------------------------------\n");
    }
}