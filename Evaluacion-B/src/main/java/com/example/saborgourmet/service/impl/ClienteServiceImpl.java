package com.example.saborgourmet.service.impl;

import com.example.saborgourmet.model.Cliente;
import com.example.saborgourmet.repository.ClienteRepository;
import com.example.saborgourmet.service.ClienteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository) { this.clienteRepository = clienteRepository; }

    @Override
    public Cliente save(Cliente c) { return clienteRepository.save(c); }

    @Override
    public Cliente findById(Long id) { return clienteRepository.findById(id).orElse(null); }

    @Override
    public List<Cliente> findAll() { return clienteRepository.findAll(); }

    @Override
    public void delete(Long id) { clienteRepository.deleteById(id); }
}
