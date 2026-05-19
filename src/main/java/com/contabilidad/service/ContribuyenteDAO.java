package com.contabilidad.service;

import com.contabilidad.config.DatabaseConnection;
import com.contabilidad.model.Contribuyente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContribuyenteDAO {
    
    public List<Contribuyente> listar() throws SQLException {
        List<Contribuyente> lista = new ArrayList<>();
        String sql = "SELECT * FROM contribuyente";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(extraer(rs));
            }
        }
        return lista;
    }

    public void insertar(Contribuyente c) throws SQLException {
        String sql = "INSERT INTO contribuyente (nombre, rfc, curp, regimen, actividad, email, telefono) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, c.getNombre());
            pstmt.setString(2, c.getRfc());
            pstmt.setString(3, c.getCurp());
            pstmt.setString(4, c.getRegimen());
            pstmt.setString(5, c.getActividad());
            pstmt.setString(6, c.getEmail());
            pstmt.setString(7, c.getTelefono());
            pstmt.executeUpdate();
        }
    }

    public void actualizar(Contribuyente c) throws SQLException {
        String sql = "UPDATE contribuyente SET nombre=?, rfc=?, curp=?, regimen=?, actividad=?, email=?, telefono=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, c.getNombre());
            pstmt.setString(2, c.getRfc());
            pstmt.setString(3, c.getCurp());
            pstmt.setString(4, c.getRegimen());
            pstmt.setString(5, c.getActividad());
            pstmt.setString(6, c.getEmail());
            pstmt.setString(7, c.getTelefono());
            pstmt.setInt(8, c.getId());
            pstmt.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM contribuyente WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    private Contribuyente extraer(ResultSet rs) throws SQLException {
        return new Contribuyente(
            rs.getInt("id"),
            rs.getString("nombre"),
            rs.getString("rfc"),
            rs.getString("curp"),
            rs.getString("regimen"),
            rs.getString("actividad"),
            rs.getString("email"),
            rs.getString("telefono")
        );
    }
}
