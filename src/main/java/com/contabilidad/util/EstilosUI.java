package com.contabilidad.util;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class EstilosUI {
    public static final Color COLOR_PRIMARIO = Color.decode("#2C3E50");
    public static final Color COLOR_ACENTO = Color.decode("#27AE60");
    public static final Color COLOR_DESTRUCTIVO = Color.decode("#E74C3C");
    public static final Color COLOR_FONDO = Color.decode("#E0E0E0");
    public static final Color COLOR_BORDE = Color.decode("#95A5A6");
    public static final Color COLOR_INPUT = Color.WHITE;

    public static Border getBordeVisible() {
        return BorderFactory.createLineBorder(COLOR_BORDE, 1);
    }

    public static void aplicarEstiloBoton(JButton boton, boolean esAcento) {
        boton.setBackground(esAcento ? COLOR_ACENTO : COLOR_PRIMARIO);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void aplicarEstiloCampo(JTextField campo) {
        campo.setBackground(COLOR_INPUT);
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COLOR_BORDE, 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
    }
}
