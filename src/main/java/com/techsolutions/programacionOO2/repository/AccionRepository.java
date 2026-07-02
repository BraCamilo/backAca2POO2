package com.techsolutions.programacionOO2.repository;

import com.techsolutions.programacionOO2.entity.Accion;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccionRepository extends JpaRepository<Accion, Long> {
    List<Accion> findAllByOrderByIdDesc();
    Optional<Accion> findTopByOrderByIdDesc();
}
