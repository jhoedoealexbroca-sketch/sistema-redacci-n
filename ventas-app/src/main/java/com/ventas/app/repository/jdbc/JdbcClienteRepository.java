package com.ventas.app.repository.jdbc;

import com.ventas.app.domain.Cliente;
import com.ventas.app.repository.BaseRepository;
import com.ventas.app.repository.ClienteRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcClienteRepository extends BaseRepository implements ClienteRepository {

    @Override
    public Cliente guardar(Cliente cliente) {
        String sql = "INSERT INTO clientes (documento, nombres, apellidos, telefono, email, activo) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, cliente.documento());
            ps.setString(2, cliente.nombres());
            ps.setString(3, cliente.apellidos());
            ps.setString(4, cliente.telefono());
            ps.setString(5, cliente.email());
            ps.setBoolean(6, cliente.activo());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    long id = rs.getLong(1);
                    return new Cliente(id, cliente.documento(), cliente.nombres(), cliente.apellidos(),
                            cliente.telefono(), cliente.email(), cliente.activo(), LocalDateTime.now());
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error guardando cliente", e);
        }
        throw new IllegalStateException("No se pudo obtener el ID generado");
    }

    @Override
    public Optional<Cliente> buscarPorDocumento(String documento) {
        String sql = "SELECT * FROM clientes WHERE documento = ?";
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, documento);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error buscando cliente por documento", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Cliente> buscarPorNombre(String nombreParcial) {
        String sql = "SELECT * FROM clientes WHERE CONCAT(nombres, ' ', apellidos) LIKE ? LIMIT 20";
        List<Cliente> clientes = new ArrayList<>();
        try (Connection conn = getDataSource().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombreParcial + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    clientes.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error buscando clientes por nombre", e);
        }
        return clientes;
    }

    private Cliente mapRow(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getLong("id"),
                rs.getString("documento"),
                rs.getString("nombres"),
                rs.getString("apellidos"),
                rs.getString("telefono"),
                rs.getString("email"),
                rs.getBoolean("activo"),
                rs.getTimestamp("creado_en").toLocalDateTime()
        );
    }
}
