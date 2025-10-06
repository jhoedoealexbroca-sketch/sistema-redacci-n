package com.ventas.app.domain;

import java.time.LocalDateTime;

public record Cliente(Long id,
                      String documento,
                      String nombres,
                      String apellidos,
                      String telefono,
                      String email,
                      boolean activo,
                      LocalDateTime creadoEn) {
}
