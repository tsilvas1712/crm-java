package br.com.ntsistemasweb.services;

import java.util.List;
import java.util.Optional;

import br.com.ntsistemasweb.core.service.Service;
import br.com.ntsistemasweb.models.Cliente;
import br.com.ntsistemasweb.repositories.ClienteRepository;

public class ClienteService implements Service<Cliente, Long> {
    private final ClienteRepository repository;

    public ClienteService() {
        this(new ClienteRepository());
    }

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cliente save(Cliente cliente) {
        validar(cliente);
        return repository.save(cliente);
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Cliente> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    private void validar(Cliente cliente) {
        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do cliente e obrigatorio");
        }

        if (cliente.getEmail() == null || cliente.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("O email do cliente e obrigatorio");
        }
    }
}