package com.visiotech.minibancogradle.infrastructure.persistence;

import com.visiotech.minibancogradle.domain.model.Cuenta;
import com.visiotech.minibancogradle.domain.repository.CuentaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaCuentaRepository implements CuentaRepository{

    private final CuentaJpaRepository jpa;

    public JpaCuentaRepository(CuentaJpaRepository jpa){
        this.jpa=jpa;
    }

    @Override
    public Cuenta guardar(Cuenta cuenta){
        String id = cuenta.getId().toString();
        CuentaJpaEntity entidad = jpa.findById(id)
                .map(existente -> {
                    existente.setSaldo(cuenta.getSaldo());
                    return existente;
                })
                .orElseGet(() -> new CuentaJpaEntity(id, cuenta.getTitular(), cuenta.getSaldo()));
        return aDominio(jpa.save(entidad));
    }

    @Override
    public Optional<Cuenta> buscarPorId(UUID id){
        return jpa.findById(id.toString()).map(this::aDominio);
    }


    public Cuenta aDominio(CuentaJpaEntity entidad){
        return new Cuenta(UUID.fromString(entidad.getId()), entidad.getTitular(), entidad.getSaldo());

    }



}
