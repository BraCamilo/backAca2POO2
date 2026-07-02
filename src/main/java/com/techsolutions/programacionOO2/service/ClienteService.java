package com.techsolutions.programacionOO2.service;

import com.techsolutions.programacionOO2.entity.Cliente;
import com.techsolutions.programacionOO2.repository.ClienteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listar() {
        return clienteRepository.findAllByOrderByAtendidoAscPreferencialDescOrdenLlegadaAscIdAsc();
    }

    public List<Cliente> pendientes() {
        return clienteRepository.findByAtendidoFalseOrderByPreferencialDescOrdenLlegadaAscIdAsc();
    }

    public Cliente registrar(Cliente cliente) {
        cliente.setAtendido(false);
        if (cliente.getPreferencial() == null) {
            cliente.setPreferencial(false);
        }
        if (cliente.getOrdenLlegada() == null) {
            cliente.setOrdenLlegada((int) clienteRepository.count() + 1);
        }
        return clienteRepository.save(cliente);
    }

    public Cliente atenderSiguiente() {
        Cliente cliente = clienteRepository.findFirstByAtendidoFalseOrderByPreferencialDescOrdenLlegadaAscIdAsc()
                .orElseThrow(() -> new IllegalStateException("La cola esta vacia"));
        cliente.setAtendido(true);
        return clienteRepository.save(cliente);
    }

    public void cargarDatosIniciales() {
        if (!clienteRepository.findAll().isEmpty()) {
            return;
        }
        for (int i = 1; i <= 15; i++) {
            Cliente cliente = new Cliente();
            cliente.setNombre("Cliente " + i);
            cliente.setDocumento("CC-" + (1000 + i));
            cliente.setPreferencial(i == 3 || i == 9 || i == 14);
            cliente.setOrdenLlegada(i);
            cliente.setAtendido(false);
            clienteRepository.save(cliente);
        }
    }
}
