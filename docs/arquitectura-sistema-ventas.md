# Arquitectura propuesta - Sistema de Ventas Moderno

Este documento describe la arquitectura base y el roadmap funcional para un sistema de ventas desarrollado en Java (NetBeans) con base de datos MySQL.

## Características principales

- **Autenticación** con usuarios gestionados desde el módulo de administración.
- **Dashboard moderno** con navegación lateral y área central con pestañas.
- **Módulo de facturación** con búsqueda/autocompletado de clientes y materiales.
- **Gestión integral** de clientes, materiales, usuarios y facturación.
- **Analítica** con gráficos de ventas por rango de fechas (diario, mensual, anual).
- **Exportación a Excel** de ventas filtradas.
- **Generación de PDF/impresión** de comprobantes.

## Capas del sistema

1. **Presentación (Swing/JavaFX):** vistas de login, dashboard y módulos específicos. NetBeans GUI Builder puede utilizarse para crear los formularios.
2. **Servicio:** lógica de negocio (validaciones, cálculos de totales, interacción con repositorios).
3. **Persistencia:** repositorios JDBC con pool de conexiones HikariCP.
4. **Base de datos:** MySQL con procedimientos para reportes y vistas materializadas para optimizar analítica.

## Flujo de trabajo recomendado

1. **Login:** validar usuario activo y contraseña (BCrypt).
2. **Dashboard:** cargar módulos mediante pestañas; la pestaña predeterminada es Facturación.
3. **Facturación:**
   - Autocompletar clientes y materiales.
   - Permitir registrar nuevos clientes sin abandonar la venta.
   - Calcular subtotal, impuestos y totales en tiempo real.
   - Manejar combinaciones de pago (efectivo, transferencias Interbank/BCP).
   - Generar PDF o enviar a impresora según configuración.
4. **Gestión:** mantenimiento CRUD de entidades.
5. **Analítica:** gráficos de líneas/barras con JFreeChart, filtros de fechas y exportación.

## Consideraciones adicionales

- Implementar **auditoría** (quién creó/modificó registros).
- Usar **roles/permisos** (administrador, vendedor, analista).
- Manejar **configuración externa** mediante `application.properties` o variables del sistema.
- Añadir **pruebas unitarias** para servicios críticos.

## Roadmap de implementación

1. Definir modelos de dominio y repositorios (completado en el arquetipo Maven).
2. Diseñar vistas con NetBeans (GUI Builder) basadas en los paneles placeholder.
3. Conectar repositorios reales y lógica de negocio.
4. Implementar reportes y exportación.
5. Integrar generación de PDF (iText/OpenPDF) y conectividad con impresoras.

## Recursos sugeridos

- [NetBeans GUI Builder](https://netbeans.apache.org/kb/docs/java/gui-builder.html)
- [JFreeChart](https://www.jfree.org/jfreechart/)
- [Apache POI](https://poi.apache.org/components/spreadsheet/)

