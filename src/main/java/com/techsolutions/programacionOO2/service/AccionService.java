package com.techsolutions.programacionOO2.service;

import com.techsolutions.programacionOO2.entity.Accion;
import com.techsolutions.programacionOO2.repository.AccionRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AccionService {

    private final AccionRepository accionRepository;

    public AccionService(AccionRepository accionRepository) {
        this.accionRepository = accionRepository;
    }

    public List<Accion> listarPila() {
        return accionRepository.findAllByOrderByIdDesc();
    }

    public Accion registrar(Accion accion) {
        accion.setFechaRegistro(LocalDateTime.now());
        return accionRepository.save(accion);
    }

    public Accion deshacer() {
        Accion ultima = accionRepository.findTopByOrderByIdDesc()
                .orElseThrow(() -> new IllegalStateException("No hay acciones para deshacer"));
        accionRepository.delete(ultima);
        return ultima;
    }

    public void cargarDatosIniciales() {
        if (!accionRepository.findAll().isEmpty()) {
            return;
        }
        registrar(crear("Escribir texto", "Se escribio el titulo del documento"));
        registrar(crear("Copiar contenido", "Se copio el primer parrafo"));
        registrar(crear("Pegar contenido", "Se pego contenido en la segunda pagina"));
        registrar(crear("Borrar texto", "Se borro una palabra repetida"));
    }

    private Accion crear(String tipo, String descripcion) {
        Accion accion = new Accion();
        accion.setTipo(tipo);
        accion.setDescripcion(descripcion);
        return accion;
    }
}
