package com.techsolutions.programacionOO2.repository;

import com.techsolutions.programacionOO2.entity.Cliente;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    List<Cliente> findAllByOrderByAtendidoAscPreferencialDescOrdenLlegadaAscIdAsc();
    List<Cliente> findByAtendidoFalseOrderByPreferencialDescOrdenLlegadaAscIdAsc();
    Optional<Cliente> findFirstByAtendidoFalseOrderByPreferencialDescOrdenLlegadaAscIdAsc();
}
