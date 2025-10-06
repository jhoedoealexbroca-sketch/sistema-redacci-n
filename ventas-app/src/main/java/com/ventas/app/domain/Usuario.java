package com.ventas.app.domain;

import java.time.LocalDateTime;

public record Usuario(Long id,
                      String username,
                      String passwordHash,
                      String nombres,
                      String apellidos,
                      String rol,
                      boolean activo,
                      LocalDateTime ultimoAcceso,
                      LocalDateTime creadoEn) {
}
