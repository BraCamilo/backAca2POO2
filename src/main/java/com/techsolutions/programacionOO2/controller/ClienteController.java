package com.techsolutions.programacionOO2.controller;

import com.techsolutions.programacionOO2.entity.Cliente;
import com.techsolutions.programacionOO2.service.ClienteService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listar();
    }

    @GetMapping("/pendientes")
    public List<Cliente> pendientes() {
        return clienteService.pendientes();
    }

    @PostMapping
    public Cliente registrar(@Valid @RequestBody Cliente cliente) {
        return clienteService.registrar(cliente);
    }

    @PostMapping("/atender")
    public Cliente atenderSiguiente() {
        return clienteService.atenderSiguiente();
    }
}
