package com.techsolutions.programacionOO2.service;

import com.techsolutions.programacionOO2.entity.Participante;
import com.techsolutions.programacionOO2.repository.ParticipanteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ParticipanteService {

    private final ParticipanteRepository participanteRepository;

    public ParticipanteService(ParticipanteRepository participanteRepository) {
        this.participanteRepository = participanteRepository;
    }

    public List<Participante> listar() {
        return participanteRepository.findAll();
    }

    public Participante registrar(Participante participante) {
        if (participanteRepository.existsByCorreoIgnoreCase(participante.getCorreo())) {
            throw new IllegalArgumentException("El participante ya existe en el conjunto");
        }
        return participanteRepository.save(participante);
    }

    public void eliminar(Long id) {
        participanteRepository.deleteById(id);
    }

    public void cargarDatosIniciales() {
        if (!participanteRepository.findAll().isEmpty()) {
            return;
        }
        registrar(crear("Mariana Cano", "mariana@evento.com", "TechSolutions"));
        registrar(crear("Pedro Salas", "pedro@evento.com", "DataBank"));
        registrar(crear("Nicolas Vera", "nicolas@evento.com", "CloudLab"));
    }

    private Participante crear(String nombre, String correo, String empresa) {
        Participante participante = new Participante();
        participante.setNombre(nombre);
        participante.setCorreo(correo);
        participante.setEmpresa(empresa);
        return participante;
    }
}
