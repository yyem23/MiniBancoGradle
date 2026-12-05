package com.visiotech.minibancogradle.domain.repository;

import com.visiotech.minibancogradle.domain.model.Cuenta;

import java.util.Optional;
import java.util.UUID;

public interface CuentaRepository {

    Cuenta guardar(Cuenta cuenta);

    Optional<Cuenta> buscarPorId(UUID id);
}
