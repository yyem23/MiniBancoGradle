package com.visiotech.minibancogradle.infrastructure.persistence.web;

import com.visiotech.minibancogradle.application.CuentaService;
import com.visiotech.minibancogradle.domain.model.Cuenta;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    private final CuentaService service;

    public CuentaController(CuentaService service){
        this.service=service;
    }

    @PostMapping
    public ResponseEntity<CuentaResponse> abrir(@Valid @RequestBody CrearCuentaRequest request,
                                                UriComponentsBuilder uriBuilder) {
        Cuenta cuenta = service.abrirCuenta(request.titular(), request.saldoInicial());
        URI location = uriBuilder.path("/api/cuentas/{id}").buildAndExpand(cuenta.getId()).toUri();
        return ResponseEntity.created(location).body(CuentaResponse.from(cuenta));
    }

    @GetMapping("/{id}")
    public CuentaResponse consultar(@PathVariable UUID id) {
        return CuentaResponse.from(service.consultar(id));
    }

    @PostMapping("/{id}/ingresos")
    public CuentaResponse ingresar(@PathVariable UUID id, @Valid @RequestBody MovimientoRequest request) {
        return CuentaResponse.from(service.ingresar(id, request.importe()));
    }

    @PostMapping("/{id}/retiradas")
    public CuentaResponse retirar(@PathVariable UUID id, @Valid @RequestBody MovimientoRequest request) {
        return CuentaResponse.from(service.retirar(id, request.importe()));
    }


}
