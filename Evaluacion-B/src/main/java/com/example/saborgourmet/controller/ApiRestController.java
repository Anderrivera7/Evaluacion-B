package com.example.saborgourmet.controller;

import com.example.saborgourmet.model.Cliente;
import com.example.saborgourmet.service.ClienteService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiRestController {
    private final ClienteService clienteService;
    public ApiRestController(ClienteService clienteService) { this.clienteService = clienteService; }

    @GetMapping("/clientes")
    public List<Cliente> listarClientes() { return clienteService.findAll(); }

    @GetMapping("/clientes/{id}")
    public Cliente obtenerCliente(@PathVariable Long id) { return clienteService.findById(id); }

    @PostMapping("/clientes")
    public Cliente crearCliente(@Valid @RequestBody Cliente c) { return clienteService.save(c); }

    @PutMapping("/clientes/{id}")
    public Cliente actualizarCliente(@PathVariable Long id, @Valid @RequestBody Cliente c) {
        Cliente cur = clienteService.findById(id);
        if (cur == null) return null;
        cur.setDni(c.getDni());
        cur.setNombres(c.getNombres());
        cur.setApellidos(c.getApellidos());
        cur.setTelefono(c.getTelefono());
        cur.setCorreo(c.getCorreo());
        cur.setActivo(c.isActivo());
        return clienteService.save(cur);
    }

    @DeleteMapping("/clientes/{id}")
    public void eliminarCliente(@PathVariable Long id) { clienteService.delete(id); }
}
