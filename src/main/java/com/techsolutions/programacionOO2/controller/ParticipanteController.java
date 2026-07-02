package com.techsolutions.programacionOO2.controller;

import com.techsolutions.programacionOO2.entity.Participante;
import com.techsolutions.programacionOO2.service.ParticipanteService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/participantes")
public class ParticipanteController {

    private final ParticipanteService participanteService;

    public ParticipanteController(ParticipanteService participanteService) {
        this.participanteService = participanteService;
    }

    @GetMapping
    public List<Participante> listar() {
        return participanteService.listar();
    }

    @PostMapping
    public Participante registrar(@Valid @RequestBody Participante participante) {
        return participanteService.registrar(participante);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        participanteService.eliminar(id);
    }
}
