package com.proyectoiub.gui;

import com.iub.servicios.Servicios;
import com.proyectoiub.entidades.Curso;
import com.proyectoiub.entidades.Estudiante;
import com.proyectoiub.entidades.Inscripcion;
import com.proyectoiub.infraestructure.DatabaseConfig;

import javax.swing.JComboBox;

public class InscripcionFormulario extends FormularioBase implements Recargable {
    private final JComboBox<Curso> curso = agregarCombo("Curso:");
    private final JComboBox<Estudiante> estudiante = agregarCombo("Estudiante:");

    public InscripcionFormulario() {
        super("Inscribir estudiante en curso");
        agregarBoton("Actualizar listas", this::cargarCombos);
        agregarBoton("Guardar inscripcion", this::registrar);
        recargarDatos();
    }

    @Override
    public void recargarDatos() {
        try {
            cargarCombos();
        } catch (Exception ex) {
            mensajeError("No se pudieron cargar cursos y estudiantes: " + ex.getMessage());
        }
    }

    private void cargarCombos() throws Exception {
        try (DatabaseConfig db = new DatabaseConfig()) {
            curso.setModel(modelo(db.getCursoDao().queryForAll()));
            estudiante.setModel(modelo(db.getEstudianteDao().queryForAll()));
        }
    }

    private void registrar() throws Exception {
        Curso cursoSeleccionado = (Curso) curso.getSelectedItem();
        Estudiante estudianteSeleccionado = (Estudiante) estudiante.getSelectedItem();
        if (cursoSeleccionado == null) {
            throw new IllegalArgumentException("Primero registra un curso.");
        }
        if (estudianteSeleccionado == null) {
            throw new IllegalArgumentException("Primero registra un estudiante.");
        }

        try (DatabaseConfig db = new DatabaseConfig()) {
            Inscripcion inscripcion = Servicios.crearInscripcion(
                    db.getInscripcionDao(),
                    cursoSeleccionado,
                    estudianteSeleccionado
            );
            mensajeOk("Inscripcion guardada: " + inscripcion);
        }
    }
}

