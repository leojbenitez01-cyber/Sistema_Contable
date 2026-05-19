package com.contabilidad.gui;

import com.contabilidad.model.Contribuyente;
import com.contabilidad.util.EstilosUI;
import javax.swing.*;
import java.awt.*;

public class TaxpayerForm extends JDialog {
    private JTextField txtNombre, txtRFC, txtCURP, txtActividad, txtEmail, txtTelefono;
    private JComboBox<String> cbRegimen;
    private boolean guardado = false;
    private Contribuyente contribuyente;

    public TaxpayerForm(Frame parent, Contribuyente c) {
        super(parent, (c == null ? "Nuevo Contribuyente" : "Editar Contribuyente"), true);
        this.contribuyente = (c == null) ? new Contribuyente() : c;
        
        setLayout(new BorderLayout());
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(EstilosUI.COLOR_FONDO);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campos
        int y = 0;
        addLabelAndField(panel, "Nombre Completo:", txtNombre = new JTextField(20), y++, gbc);
        addLabelAndField(panel, "RFC:", txtRFC = new JTextField(15), y++, gbc);
        addLabelAndField(panel, "CURP:", txtCURP = new JTextField(18), y++, gbc);
        
        gbc.gridx = 0; gbc.gridy = y;
        panel.add(new JLabel("Rgimen Fiscal:"), gbc);
        cbRegimen = new JComboBox<>(new String[]{"RESICO", "Actividad Empresarial", "Honorarios"});
        gbc.gridx = 1;
        panel.add(cbRegimen, gbc);
        y++;

        addLabelAndField(panel, "Actividad Econmica:", txtActividad = new JTextField(20), y++, gbc);
        addLabelAndField(panel, "Email:", txtEmail = new JTextField(20), y++, gbc);
        addLabelAndField(panel, "Telfono:", txtTelefono = new JTextField(15), y++, gbc);

        // Cargar datos si es edicin
        if (c != null) {
            txtNombre.setText(c.getNombre());
            txtRFC.setText(c.getRfc());
            txtCURP.setText(c.getCurp());
            cbRegimen.setSelectedItem(c.getRegimen());
            txtActividad.setText(c.getActividad());
            txtEmail.setText(c.getEmail());
            txtTelefono.setText(c.getTelefono());
        }

        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(EstilosUI.COLOR_FONDO);
        JButton btnGuardar = new JButton("Guardar");
        EstilosUI.aplicarEstiloBoton(btnGuardar, true);
        btnGuardar.addActionListener(e -> guardar());

        JButton btnCancelar = new JButton("Cancelar");
        EstilosUI.aplicarEstiloBoton(btnCancelar, false);
        btnCancelar.addActionListener(e -> dispose());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);

        add(panel, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(parent);
    }

    private void addLabelAndField(JPanel p, String label, JTextField field, int y, GridBagConstraints gbc) {
        gbc.gridx = 0; gbc.gridy = y;
        p.add(new JLabel(label), gbc);
        EstilosUI.aplicarEstiloCampo(field);
        gbc.gridx = 1;
        p.add(field, gbc);
    }

    private void guardar() {
        if (txtNombre.getText().isEmpty() || txtRFC.getText().length() < 12) {
            JOptionPane.showMessageDialog(this, "Por favor complete los campos obligatorios y valide el RFC.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        contribuyente.setNombre(txtNombre.getText());
        contribuyente.setRfc(txtRFC.getText().toUpperCase());
        contribuyente.setCurp(txtCURP.getText().toUpperCase());
        contribuyente.setRegimen(cbRegimen.getSelectedItem().toString());
        contribuyente.setActividad(txtActividad.getText());
        contribuyente.setEmail(txtEmail.getText());
        contribuyente.setTelefono(txtTelefono.getText());

        guardado = true;
        dispose();
    }

    public boolean isGuardado() { return guardado; }
    public Contribuyente getContribuyente() { return contribuyente; }
}
