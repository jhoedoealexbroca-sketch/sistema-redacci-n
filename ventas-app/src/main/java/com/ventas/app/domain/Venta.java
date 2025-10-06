package com.ventas.app.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record Venta(Long id,
                    String numeroDocumento,
                    Cliente cliente,
                    Usuario vendedor,
                    BigDecimal subtotal,
                    BigDecimal total,
                    BigDecimal pagoEfectivo,
                    BigDecimal pagoTransferencia,
                    String bancoTransferencia,
                    String medioPago,
                    LocalDateTime fechaEmision,
                    List<DetalleVenta> detalles) {
}
