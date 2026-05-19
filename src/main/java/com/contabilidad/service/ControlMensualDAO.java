package com.contabilidad.service;

import com.contabilidad.config.DatabaseConnection;
import com.contabilidad.model.ControlMensual;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ControlMensualDAO {

    public List<ControlMensual> listarPorAnio(int contribuyenteId, int anio) throws SQLException {
        List<ControlMensual> lista = new ArrayList<>();
        String sql = "SELECT * FROM control_mensual WHERE contribuyente_id = ? AND anio = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, contribuyenteId);
            pstmt.setInt(2, anio);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add(new ControlMensual(
                    rs.getInt("id"),
                    rs.getInt("contribuyente_id"),
                    rs.getInt("anio"),
                    rs.getInt("mes"),
                    rs.getString("isr"),
                    rs.getString("iva"),
                    rs.getString("diot"),
                    rs.getString("anual"),
                    rs.getString("pagos_provisionales")
                ));
            }
        }
        return lista;
    }

    public void upsert(ControlMensual c) throws SQLException {
        String sql = "INSERT INTO control_mensual (contribuyente_id, anio, mes, isr, iva, diot, anual, pagos_provisionales) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE isr=?, iva=?, diot=?, anual=?, pagos_provisionales=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, c.getContribuyenteId());
            pstmt.setInt(2, c.getAnio());
            pstmt.setInt(3, c.getMes());
            pstmt.setString(4, c.getIsr());
            pstmt.setString(5, c.getIva());
            pstmt.setString(6, c.getDiot());
            pstmt.setString(7, c.getAnual());
            pstmt.setString(8, c.getPagosProvisionales());
            
            pstmt.setString(9, c.getIsr());
            pstmt.setString(10, c.getIva());
            pstmt.setString(11, c.getDiot());
            pstmt.setString(12, c.getAnual());
            pstmt.setString(13, c.getPagosProvisionales());
            
            pstmt.executeUpdate();
        }
    }
}
