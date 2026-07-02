package com.techsolutions.programacionOO2.config;

import com.techsolutions.programacionOO2.service.AccionService;
import com.techsolutions.programacionOO2.service.ClienteService;
import com.techsolutions.programacionOO2.service.EstudianteService;
import com.techsolutions.programacionOO2.service.ParticipanteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
            EstudianteService estudianteService,
            AccionService accionService,
            ClienteService clienteService,
            ParticipanteService participanteService
    ) {
        return args -> {
            estudianteService.cargarDatosIniciales();
            accionService.cargarDatosIniciales();
            clienteService.cargarDatosIniciales();
            participanteService.cargarDatosIniciales();
        };
    }
}
