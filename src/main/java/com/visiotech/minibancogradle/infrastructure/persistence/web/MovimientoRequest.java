package com.visiotech.minibancogradle.infrastructure.persistence.web;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record MovimientoRequest(@NotNull @Positive BigDecimal importe) {
}
