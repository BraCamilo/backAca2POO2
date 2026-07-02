package com.techsolutions.programacionOO2.repository;

import com.techsolutions.programacionOO2.entity.Participante;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipanteRepository extends JpaRepository<Participante, Long> {
    Optional<Participante> findByCorreoIgnoreCase(String correo);
    boolean existsByCorreoIgnoreCase(String correo);
}
