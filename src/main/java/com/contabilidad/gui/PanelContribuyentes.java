package com.contabilidad.gui;

import com.contabilidad.model.Contribuyente;
import com.contabilidad.service.ContribuyenteDAO;
import com.contabilidad.util.EstilosUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PanelContribuyentes extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private ContribuyenteDAO dao = new ContribuyenteDAO();

    public PanelContribuyentes() {
        setLayout(new BorderLayout());
        setBackground(EstilosUI.COLOR_FONDO);

        initTable();
        cargarDatos();
    }

    private void initTable() {
        String[] columns = {"ID", "RFC", "Nombre", "Regimen", "Email", "Telefono"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(model);
        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setBackground(EstilosUI.COLOR_PRIMARIO);
        table.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(EstilosUI.getBordeVisible());
        add(scroll, BorderLayout.CENTER);

        // Toolbar local para CRUD
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setBackground(Color.WHITE);
        toolBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, EstilosUI.COLOR_BORDE));

        JButton btnAdd = new JButton("Agregar");
        JButton btnEdit = new JButton("Editar");
        JButton btnDelete = new JButton("Eliminar");

        btnAdd.addActionListener(e -> agregar());
        btnEdit.addActionListener(e -> editar());
        btnDelete.addActionListener(e -> eliminar());

        toolBar.add(btnAdd);
        toolBar.add(btnEdit);
        toolBar.add(btnDelete);
        add(toolBar, BorderLayout.NORTH);
    }

    private void cargarDatos() {
        try {
            model.setRowCount(0);
            List<Contribuyente> lista = dao.listar();
            for (Contribuyente c : lista) {
                model.addRow(new Object[]{c.getId(), c.getRfc(), c.getNombre(), c.getRegimen(), c.getEmail(), c.getTelefono()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar contribuyentes: " + e.getMessage());
        }
    }

    private void agregar() {
        TaxpayerForm form = new TaxpayerForm((Frame) SwingUtilities.getWindowAncestor(this), null);
        form.setVisible(true);
        if (form.isGuardado()) {
            try {
                dao.insertar(form.getContribuyente());
                cargarDatos();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
            }
        }
    }

    private void editar() {
        int row = table.getSelectedRow();
        if (row == -1) return;
        
        int id = (int) model.getValueAt(row, 0);
        // Aqu deberamos obtener el objeto completo del DAO o de la lista
        try {
            // Simplificacin: Re-obtener o usar datos de la tabla
            Contribuyente c = new Contribuyente();
            c.setId(id);
            c.setNombre((String) model.getValueAt(row, 2));
            c.setRfc((String) model.getValueAt(row, 1));
            c.setRegimen((String) model.getValueAt(row, 3));
            c.setEmail((String) model.getValueAt(row, 4));
            c.setTelefono((String) model.getValueAt(row, 5));

            TaxpayerForm form = new TaxpayerForm((Frame) SwingUtilities.getWindowAncestor(this), c);
            form.setVisible(true);
            if (form.isGuardado()) {
                dao.actualizar(form.getContribuyente());
                cargarDatos();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al editar: " + e.getMessage());
        }
    }

    private void eliminar() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        int id = (int) model.getValueAt(row, 0);
        int opt = JOptionPane.showConfirmDialog(this, "Est seguro de eliminar este contribuyente?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opt == JOptionPane.YES_OPTION) {
            try {
                dao.eliminar(id);
                cargarDatos();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al eliminar: " + e.getMessage());
            }
        }
    }
}
