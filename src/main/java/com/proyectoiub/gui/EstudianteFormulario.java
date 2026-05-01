package com.proyectoiub.gui;

import com.iub.servicios.Servicios;
import com.proyectoiub.entidades.Estudiante;
import com.proyectoiub.infraestructure.DatabaseConfig;

import javax.swing.JTextField;

public class EstudianteFormulario extends FormularioBase {
    private final JTextField nombre = agregarCampo("Nombre:");
    private final JTextField identificacion = agregarCampo("Identificacion:");
    private final JTextField email = agregarCampo("Email:");
    private final JTextField matricula = agregarCampo("Matricula:");
    private final JTextField promedio = agregarCampo("Promedio:");

    public EstudianteFormulario() {
        super("Registrar estudiante");
        agregarBoton("Guardar estudiante", this::registrar);
    }

    private void registrar() throws Exception {
        double valorPromedio = decimal(promedio, "Promedio");
        if (valorPromedio < 0 || valorPromedio > 5) {
            throw new IllegalArgumentException("Promedio debe estar entre 0 y 5.");
        }

        try (DatabaseConfig db = new DatabaseConfig()) {
            Estudiante estudiante = Servicios.crearEstudiante(
                    db.getEstudianteDao(),
                    texto(nombre, "Nombre"),
                    texto(identificacion, "Identificacion"),
                    texto(email, "Email"),
                    texto(matricula, "Matricula"),
                    valorPromedio
            );
            mensajeOk("Estudiante guardado. " + estudiante.inscribirCurso());
        }
        limpiar(nombre, identificacion, email, matricula, promedio);
    }
}

