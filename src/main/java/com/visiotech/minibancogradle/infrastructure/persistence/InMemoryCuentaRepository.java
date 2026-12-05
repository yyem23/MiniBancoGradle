package com.visiotech.minibancogradle.infrastructure.persistence;

import com.visiotech.minibancogradle.domain.model.Cuenta;
import com.visiotech.minibancogradle.domain.repository.CuentaRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;


@Repository
public class InMemoryCuentaRepository implements CuentaRepository {

    private final Map<UUID, Cuenta> cuentas = new ConcurrentHashMap<>();

    @Override
    public Cuenta guardar(Cuenta cuenta){
        cuentas.put(cuenta.getId(), cuenta);
        return cuenta;
    }

    @Override
    public Optional<Cuenta> buscarPorId(UUID id){
        return Optional.ofNullable(cuentas.get(id));
    }
}
