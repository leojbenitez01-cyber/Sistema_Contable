package com.contabilidad.gui;

import com.contabilidad.config.DatabaseConnection;
import com.contabilidad.util.EstilosUI;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginDialog extends JDialog {
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private boolean autenticado = false;

    public LoginDialog(Frame parent) {
        super(parent, "Autenticacin - Sistema Contable", true);
        setLayout(new BorderLayout());
        getContentPane().setBackground(EstilosUI.COLOR_FONDO);

        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setBackground(EstilosUI.COLOR_FONDO);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Ttulo
        JLabel lblTitulo = new JLabel("CONTROL FISCAL", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(EstilosUI.COLOR_PRIMARIO);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panelCentral.add(lblTitulo, gbc);

        // Usuario
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        panelCentral.add(new JLabel("Usuario:"), gbc);
        txtUsuario = new JTextField(15);
        EstilosUI.aplicarEstiloCampo(txtUsuario);
        gbc.gridx = 1;
        panelCentral.add(txtUsuario, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelCentral.add(new JLabel("Contrasea:"), gbc);
        txtPassword = new JPasswordField(15);
        txtPassword.setBorder(txtUsuario.getBorder());
        gbc.gridx = 1;
        panelCentral.add(txtPassword, gbc);

        // Botones
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(EstilosUI.COLOR_FONDO);
        JButton btnLogin = new JButton("Ingresar");
        EstilosUI.aplicarEstiloBoton(btnLogin, true);
        btnLogin.addActionListener(e -> validarLogin());

        JButton btnSalir = new JButton("Salir");
        EstilosUI.aplicarEstiloBoton(btnSalir, false);
        btnSalir.addActionListener(e -> System.exit(0));

        panelBotones.add(btnLogin);
        panelBotones.add(btnSalir);

        add(panelCentral, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void validarLogin() {
        String user = txtUsuario.getText();
        String pass = new String(txtPassword.getPassword());

        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user);
            pstmt.setString(2, pass);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                autenticado = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error de conexin: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isAutenticado() {
        return autenticado;
    }
}
