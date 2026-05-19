package com.contabilidad.gui;

import com.contabilidad.util.EstilosUI;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JPanel contentPanel;
    private JLabel lblStatus;

    public MainFrame() {
        setTitle("Sistema de Contabilidad y Control Fiscal - Persona Fisica");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(EstilosUI.COLOR_FONDO);

        initToolbar();
        initContentPanel();
        initStatusBar();
    }

    private void initToolbar() {
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);
        toolbar.setBackground(EstilosUI.COLOR_FONDO);
        toolbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, EstilosUI.COLOR_BORDE));

        JButton btnContribuyentes = crearBotonToolbar("Contribuyentes", "👨💼");
        btnContribuyentes.addActionListener(e -> mostrarPanel(new PanelContribuyentes()));

        JButton btnMovimientos = crearBotonToolbar("Movimientos", "💰");
        // btnMovimientos.addActionListener(e -> mostrarPanel(new PanelMovimientos())); // To be implemented

        JButton btnControlMensual = crearBotonToolbar("Control Fiscal", "📅");
        // btnControlMensual.addActionListener(e -> mostrarPanel(new PanelControlMensual())); // To be implemented

        JButton btnReportes = crearBotonToolbar("Reportes", "📊");
        btnReportes.addActionListener(e -> generarReporteEjemplo());

        JButton btnRespaldos = crearBotonToolbar("Respaldos", "💾");
        btnRespaldos.addActionListener(e -> realizarRespaldoEjemplo());

        toolbar.add(btnContribuyentes);
        toolbar.addSeparator();
        toolbar.add(btnMovimientos);
        toolbar.add(btnControlMensual);
        toolbar.addSeparator();
        toolbar.add(btnReportes);
        toolbar.add(btnRespaldos);
        toolbar.add(Box.createHorizontalGlue());

        add(toolbar, BorderLayout.NORTH);
    }

    private void mostrarPanel(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private JButton crearBotonToolbar(String texto, String emoji) {
        JButton btn = new JButton(emoji + " " + texto);
        btn.setFocusPainted(false);
        btn.setBackground(EstilosUI.COLOR_FONDO);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(Color.WHITE);
                btn.setBorder(BorderFactory.createLineBorder(EstilosUI.COLOR_BORDE, 1));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(EstilosUI.COLOR_FONDO);
                btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
            }
        });

        return btn;
    }

    private void initContentPanel() {
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(EstilosUI.COLOR_FONDO);

        mostrarPanel(new PanelDashboard());
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel crearCardStat(String titulo, String valor, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(EstilosUI.COLOR_BORDE, 2));

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setForeground(Color.GRAY);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 12));

        JLabel lblValor = new JLabel(valor, SwingConstants.CENTER);
        lblValor.setForeground(color);
        lblValor.setFont(new Font("Arial", Font.BOLD, 24));

        card.add(lblTitulo, BorderLayout.NORTH); // CORREGIDO: era "erLayout.NORTH"
        card.add(lblValor, BorderLayout.CENTER);
        card.setPreferredSize(new Dimension(200, 100));

        return card;
    }

    private void generarReporteEjemplo() {
        JOptionPane.showMessageDialog(this, "Funcion para generar Reporte PDF/Excel iniciada.\nSe exportara la lista de contribuyentes.", "Reportes", JOptionPane.INFORMATION_MESSAGE);
    }

    private void realizarRespaldoEjemplo() {
        JOptionPane.showMessageDialog(this, "Funcion de respaldo JSON iniciada.\nArchivo: respaldo_" + System.currentTimeMillis() + ".json", "Respaldos", JOptionPane.INFORMATION_MESSAGE);
    }

    private void initStatusBar() {
        lblStatus = new JLabel(" Sistema Listo | Usuario: admin");
        lblStatus.setPreferredSize(new Dimension(getWidth(), 25));
        lblStatus.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, EstilosUI.COLOR_BORDE));
        add(lblStatus, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame main = new MainFrame();
            LoginDialog login = new LoginDialog(main);
            login.setVisible(true);

            if (login.isAutenticado()) {
                main.setVisible(true);
            } else {
                System.exit(0);
            }
        });
    }
}