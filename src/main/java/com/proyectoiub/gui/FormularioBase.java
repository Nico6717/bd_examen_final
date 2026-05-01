package com.proyectoiub.gui;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

public abstract class FormularioBase extends JPanel {
    protected interface AccionFormulario {
        void ejecutar() throws Exception;
    }

    private final JPanel camposPanel;
    private int filaActual;

    protected FormularioBase(String titulo) {
        setLayout(new java.awt.BorderLayout(12, 12));
        camposPanel = new JPanel(new GridBagLayout());
        camposPanel.setBorder(BorderFactory.createTitledBorder(titulo));
        add(camposPanel, java.awt.BorderLayout.NORTH);
    }

    protected JTextField agregarCampo(String etiqueta) {
        JTextField campo = new JTextField(28);
        agregarComponente(etiqueta, campo);
        return campo;
    }

    protected <T> JComboBox<T> agregarCombo(String etiqueta) {
        JComboBox<T> combo = new JComboBox<T>();
        agregarComponente(etiqueta, combo);
        return combo;
    }

    protected void agregarBoton(String texto, AccionFormulario accion) {
        JButton boton = new JButton(texto);
        boton.addActionListener(e -> ejecutarConManejoErrores(accion));

        GridBagConstraints gbc = crearRestricciones();
        gbc.gridx = 1;
        gbc.gridy = filaActual;
        gbc.anchor = GridBagConstraints.LINE_START;
        camposPanel.add(boton, gbc);
        filaActual++;
    }

    protected void limpiar(JTextField... campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
    }

    protected int entero(JTextField campo, String nombreCampo) {
        try {
            return Integer.parseInt(texto(campo, nombreCampo));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(nombreCampo + " debe ser un numero entero.");
        }
    }

    protected double decimal(JTextField campo, String nombreCampo) {
        try {
            return Double.parseDouble(texto(campo, nombreCampo).replace(",", "."));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(nombreCampo + " debe ser un numero decimal.");
        }
    }

    protected String texto(JTextField campo, String nombreCampo) {
        String valor = campo.getText().trim();
        if (valor.isEmpty()) {
            throw new IllegalArgumentException(nombreCampo + " es obligatorio.");
        }
        return valor;
    }

    protected String hora(JTextField campo, String nombreCampo) {
        String valor = texto(campo, nombreCampo);
        if (!valor.matches("\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException(nombreCampo + " debe tener formato HH:mm.");
        }
        String[] partes = valor.split(":");
        int horas = Integer.parseInt(partes[0]);
        int minutos = Integer.parseInt(partes[1]);
        if (horas < 0 || horas > 23 || minutos < 0 || minutos > 59) {
            throw new IllegalArgumentException(nombreCampo + " no contiene una hora valida.");
        }
        return valor;
    }

    protected <T> DefaultComboBoxModel<T> modelo(List<T> datos) {
        DefaultComboBoxModel<T> modelo = new DefaultComboBoxModel<T>();
        for (T dato : datos) {
            modelo.addElement(dato);
        }
        return modelo;
    }

    protected void mensajeOk(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
    }

    protected void mensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void agregarComponente(String etiqueta, Component componente) {
        GridBagConstraints gbcEtiqueta = crearRestricciones();
        gbcEtiqueta.gridx = 0;
        gbcEtiqueta.gridy = filaActual;
        gbcEtiqueta.anchor = GridBagConstraints.LINE_END;
        camposPanel.add(new JLabel(etiqueta), gbcEtiqueta);

        GridBagConstraints gbcCampo = crearRestricciones();
        gbcCampo.gridx = 1;
        gbcCampo.gridy = filaActual;
        gbcCampo.fill = GridBagConstraints.HORIZONTAL;
        gbcCampo.weightx = 1.0;
        camposPanel.add(componente, gbcCampo);
        filaActual++;
    }

    private GridBagConstraints crearRestricciones() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        return gbc;
    }

    private void ejecutarConManejoErrores(AccionFormulario accion) {
        try {
            accion.ejecutar();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dato invalido", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error inesperado", JOptionPane.ERROR_MESSAGE);
        }
    }
}

