package com.contabilidad.service;

import com.contabilidad.config.DatabaseConnection;
import com.contabilidad.model.Movimiento;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovimientoDAO {
    
    public List<Movimiento> listarPorContribuyente(int contribuyenteId) throws SQLException {
        List<Movimiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM movimientos WHERE contribuyente_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, contribuyenteId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add(new Movimiento(
                    rs.getInt("id"),
                    rs.getInt("contribuyente_id"),
                    rs.getDate("fecha"),
                    rs.getString("tipo"),
                    rs.getString("concepto"),
                    rs.getDouble("monto"),
                    rs.getString("metodo_pago"),
                    rs.getString("categoria")
                ));
            }
        }
        return lista;
    }

    public void insertar(Movimiento m) throws SQLException {
        String sql = "INSERT INTO movimientos (contribuyente_id, fecha, tipo, concepto, monto, metodo_pago, categoria) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, m.getContribuyenteId());
            pstmt.setDate(2, m.getFecha());
            pstmt.setString(3, m.getTipo());
            pstmt.setString(4, m.getConcepto());
            pstmt.setDouble(5, m.getMonto());
            pstmt.setString(6, m.getMetodoPago());
            pstmt.setString(7, m.getCategoria());
            pstmt.executeUpdate();
        }
    }
}
