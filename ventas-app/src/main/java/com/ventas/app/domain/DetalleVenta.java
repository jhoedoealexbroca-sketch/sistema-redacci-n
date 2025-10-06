package com.ventas.app.domain;

import java.math.BigDecimal;

public record DetalleVenta(Long id,
                           Long ventaId,
                           Material material,
                           BigDecimal cantidad,
                           BigDecimal precioUnitario,
                           BigDecimal subtotal) {
}
