package com.uce.edu.pa2.api.as;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(MyApp.class, args);
    }

    public static class MyApp implements QuarkusApplication {

        @Inject
        ProcesadorTareasController procesador;

        Instrucciones instrucciones;
        @Override
        
        public int run(String... args) throws Exception {
            System.out.println("\n--- INICIANDO SISTEMA ---");
            procesador.simularPeticionUsuario(instrucciones.MANTENIMIENTO);
            procesador.simularPeticionUsuario(instrucciones.MANTENIMIENTO_PREVENTIVO );
            procesador.simularPeticionUsuario( instrucciones.COPIA_SEGURIDAD );
            return 0;
        }
    }
}