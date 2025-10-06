# Sistema de Ventas Moderno

Este repositorio contiene un arquetipo inicial para construir un sistema de ventas multifuncional en NetBeans con Java y MySQL.

## Contenido

- `ventas-app/`: Proyecto Maven importable en NetBeans con la estructura base del sistema (capas de dominio, servicios, repositorios y paneles Swing).
- `database/schema.sql`: Script para crear la base de datos MySQL `ventas_modernas`.
- `docs/arquitectura-sistema-ventas.md`: Documento de arquitectura y roadmap de implementación.

## Requisitos

- JDK 17+
- Apache NetBeans 15+
- MySQL 8+
- Maven 3.8+

## Pasos iniciales

1. Crear la base de datos ejecutando el script `database/schema.sql`.
2. Importar el proyecto Maven `ventas-app` en NetBeans.
3. Configurar las propiedades del sistema (`ventas.db.url`, `ventas.db.user`, `ventas.db.password`).
4. Implementar las pantallas utilizando NetBeans GUI Builder sobre los paneles existentes.
5. Completar la lógica de negocio en los servicios y repositorios según las necesidades específicas.

## Próximos pasos sugeridos

- Añadir autenticación con BCrypt.
- Implementar generación de PDF con OpenPDF/iText.
- Conectar reportes con JFreeChart para gráficos de ventas.
- Incorporar exportación a Excel usando Apache POI.

