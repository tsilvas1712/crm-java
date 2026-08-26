package br.com.ntsistemasweb.services;

import br.com.ntsistemasweb.core.service.Service;
import br.com.ntsistemasweb.models.Cliente;
import br.com.ntsistemasweb.models.Tenant;
import br.com.ntsistemasweb.repositories.TenantRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class TenantService implements Service<Tenant, UUID> {
    private final TenantRepository repository;

    public TenantService(TenantRepository repository) {
        this.repository = repository;
    }

    @Override
    public Tenant save(Tenant entity) {
        return null;
    }

    @Override
    public Optional<Tenant> findById(UUID uuid) {
        return Optional.empty();
    }

    @Override
    public List<Tenant> findAll() {
        return repository.findAll();
    }

    @Override
    public void deleteById(UUID uuid) {

    }
}
