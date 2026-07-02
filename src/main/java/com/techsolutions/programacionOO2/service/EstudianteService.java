package com.techsolutions.programacionOO2.service;

import com.techsolutions.programacionOO2.entity.Estudiante;
import com.techsolutions.programacionOO2.repository.EstudianteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<Estudiante> listar() {
        return estudianteRepository.findAllByOrderByOrdenInscripcionAscIdAsc();
    }

    public Estudiante agregar(Estudiante estudiante) {
        if (estudiante.getOrdenInscripcion() == null) {
            estudiante.setOrdenInscripcion(listar().size() + 1);
        }
        return estudianteRepository.save(estudiante);
    }

    public List<Estudiante> buscarPorNombre(String nombre) {
        return estudianteRepository.findByNombreContainingIgnoreCaseOrderByOrdenInscripcionAsc(nombre);
    }

    public void eliminar(Long id) {
        estudianteRepository.deleteById(id);
    }

    public void cargarDatosIniciales() {
        if (!estudianteRepository.findAll().isEmpty()) {
            return;
        }
        String[] nombres = {
                "Ana Torres", "Luis Gomez", "Camila Ruiz", "Daniel Mora", "Sofia Perez",
                "Ana Torres", "Mateo Castro", "Valentina Rios", "Juan Lopez", "Laura Diaz"
        };
        for (int i = 0; i < nombres.length; i++) {
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre(nombres[i]);
            estudiante.setCorreo("estudiante" + (i + 1) + "@correo.com");
            estudiante.setCurso("Programacion OO2");
            estudiante.setOrdenInscripcion(i + 1);
            estudianteRepository.save(estudiante);
        }
    }
}
