package com.ventas.app.domain;

import java.math.BigDecimal;

public record Material(Long id,
                       String codigo,
                       String nombre,
                       String unidadMedida,
                       BigDecimal precioUnitario,
                       boolean activo) {
}
