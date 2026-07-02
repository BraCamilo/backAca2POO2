package com.techsolutions.programacionOO2.repository;

import com.techsolutions.programacionOO2.entity.Estudiante;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    List<Estudiante> findByNombreContainingIgnoreCaseOrderByOrdenInscripcionAsc(String nombre);
    List<Estudiante> findAllByOrderByOrdenInscripcionAscIdAsc();
}
