package com.techsolutions.programacionOO2.controller;

import com.techsolutions.programacionOO2.entity.Accion;
import com.techsolutions.programacionOO2.service.AccionService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/acciones")
public class AccionController {

    private final AccionService accionService;

    public AccionController(AccionService accionService) {
        this.accionService = accionService;
    }

    @GetMapping
    public List<Accion> listarPila() {
        return accionService.listarPila();
    }

    @PostMapping
    public Accion registrar(@Valid @RequestBody Accion accion) {
        return accionService.registrar(accion);
    }

    @PostMapping("/deshacer")
    public Accion deshacer() {
        return accionService.deshacer();
    }
}
