package com.visiotech.minibancogradle.application;

import com.visiotech.minibancogradle.domain.exception.CuentaNoEncontradaException;
import com.visiotech.minibancogradle.domain.model.Cuenta;
import com.visiotech.minibancogradle.infrastructure.persistence.InMemoryCuentaRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CuentaServiceTest {

    private final CuentaService service = new CuentaService(new InMemoryCuentaRepository());

    @Test
    void abrirYConsultarDevuelveLaMismaCuenta() {
        Cuenta creada = service.abrirCuenta("Younes", new BigDecimal("100"));

        Cuenta consultada = service.consultar(creada.getId());

        assertThat(consultada.getTitular()).isEqualTo("Younes");
        assertThat(consultada.getSaldo()).isEqualByComparingTo("100");
    }

    @Test
    void ingresarActualizaElSaldoGuardado() {
        Cuenta creada = service.abrirCuenta("Younes", new BigDecimal("100"));

        service.ingresar(creada.getId(), new BigDecimal("25"));

        assertThat(service.consultar(creada.getId()).getSaldo()).isEqualByComparingTo("125");
    }

    @Test
    void consultarUnaCuentaInexistenteLanzaExcepcion() {
        assertThatThrownBy(() -> service.consultar(UUID.randomUUID()))
                .isInstanceOf(CuentaNoEncontradaException.class);
    }
}