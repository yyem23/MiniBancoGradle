package com.visiotech.minibancogradle.infrastructure.persistence.web;

import com.visiotech.minibancogradle.domain.model.Cuenta;

import java.math.BigDecimal;
import java.util.UUID;

public record CuentaResponse(UUID id, String titular, BigDecimal saldo) {

    public static CuentaResponse from(Cuenta cuenta) {
        return new CuentaResponse(cuenta.getId(), cuenta.getTitular(), cuenta.getSaldo());
    }
}

