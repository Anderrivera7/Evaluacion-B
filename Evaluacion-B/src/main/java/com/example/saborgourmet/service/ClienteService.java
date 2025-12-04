package com.example.saborgourmet.service;

import com.example.saborgourmet.model.Cliente;
import java.util.List;

public interface ClienteService {
    Cliente save(Cliente c);
    Cliente findById(Long id);
    List<Cliente> findAll();
    void delete(Long id);
}
