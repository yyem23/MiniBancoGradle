package com.visiotech.minibancogradle.application;

import com.visiotech.minibancogradle.domain.exception.CuentaNoEncontradaException;
import com.visiotech.minibancogradle.domain.model.Cuenta;
import com.visiotech.minibancogradle.domain.repository.CuentaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;


@Service
public class CuentaService {

    private final CuentaRepository repository;

    public CuentaService(CuentaRepository repository){
        this.repository=repository;
    }

    public Cuenta abrirCuenta(String titular, BigDecimal saldoInicial){
        return repository.guardar(new Cuenta(UUID.randomUUID(), titular, saldoInicial));
    }

    public Cuenta consultar(UUID id){
        return repository.buscarPorId(id).orElseThrow(() -> new CuentaNoEncontradaException(id));
    }

    public Cuenta ingresar(UUID id, BigDecimal importe){
        Cuenta cuenta = consultar(id);
        cuenta.ingresar(importe);
        return repository.guardar(cuenta);
    }

    public Cuenta retirar(UUID id, BigDecimal importe){
        Cuenta cuenta = consultar(id);
        cuenta.retirar(importe);
        return repository.guardar(cuenta);
    }
}
