package com.contabilidad.gui;

import com.contabilidad.util.EstilosUI;
import javax.swing.*;
import java.awt.*;

public class PanelDashboard extends JPanel {

    public PanelDashboard() {
        setLayout(new BorderLayout());
        setBackground(EstilosUI.COLOR_FONDO);

        JPanel panelStats = new JPanel(new GridLayout(1, 3, 20, 0));
        panelStats.setBackground(EstilosUI.COLOR_FONDO);
        panelStats.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panelStats.add(crearCardStat("INGRESOS DEL MES", "$0.00", EstilosUI.COLOR_ACENTO));
        panelStats.add(crearCardStat("EGRESOS DEL MES", "$0.00", EstilosUI.COLOR_DESTRUCTIVO));
        panelStats.add(crearCardStat("PENDIENTES FISCALES", "0", EstilosUI.COLOR_PRIMARIO));

        add(panelStats, BorderLayout.NORTH);

        // Tabla de resumen de contribuyentes
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        panelTabla.setBackground(EstilosUI.COLOR_FONDO);
        
        JLabel lblTabla = new JLabel("Resumen de Contribuyentes Recientes");
        lblTabla.setFont(new Font("Arial", Font.BOLD, 14));
        lblTabla.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panelTabla.add(lblTabla, BorderLayout.NORTH);

        String[] columns = {"RFC", "Nombre", "Regimen", "ISR", "IVA"};
        Object[][] data = {
            {"XAXX010101000", "Ejemplo Contribuyente", "RESICO", "OK", "Pendiente"}
        };
        JTable table = new JTable(data, columns);
        table.setRowHeight(25);
        table.getTableHeader().setBackground(EstilosUI.COLOR_PRIMARIO);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setBorder(EstilosUI.getBordeVisible());
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(EstilosUI.getBordeVisible());
        panelTabla.add(scroll, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.CENTER);
    }

    private JPanel crearCardStat(String titulo, String valor, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(EstilosUI.COLOR_BORDE, 1));

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setForeground(Color.GRAY);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 11));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JLabel lblValor = new JLabel(valor, SwingConstants.CENTER);
        lblValor.setForeground(color);
        lblValor.setFont(new Font("Arial", Font.BOLD, 22));
        lblValor.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(lblValor, BorderLayout.CENTER);
        card.setPreferredSize(new Dimension(200, 100));

        return card;
    }
}
