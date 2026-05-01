package com.proyectoiub.gui;

import com.iub.servicios.Servicios;
import com.proyectoiub.entidades.Profesor;
import com.proyectoiub.infraestructure.DatabaseConfig;

import javax.swing.JTextField;

public class ProfesorFormulario extends FormularioBase {
    private final JTextField nombre = agregarCampo("Nombre:");
    private final JTextField identificacion = agregarCampo("Identificacion:");
    private final JTextField email = agregarCampo("Email:");
    private final JTextField especialidad = agregarCampo("Especialidad:");
    private final JTextField salario = agregarCampo("Salario:");

    public ProfesorFormulario() {
        super("Registrar profesor");
        agregarBoton("Guardar profesor", this::registrar);
    }

    private void registrar() throws Exception {
        double valorSalario = decimal(salario, "Salario");
        if (valorSalario < 0) {
            throw new IllegalArgumentException("Salario no puede ser negativo.");
        }

        try (DatabaseConfig db = new DatabaseConfig()) {
            Profesor profesor = Servicios.crearProfesor(
                    db.getProfesorDao(),
                    texto(nombre, "Nombre"),
                    texto(identificacion, "Identificacion"),
                    texto(email, "Email"),
                    texto(especialidad, "Especialidad"),
                    valorSalario
            );
            mensajeOk("Profesor guardado. " + profesor.dictarClase());
        }
        limpiar(nombre, identificacion, email, especialidad, salario);
    }
}

