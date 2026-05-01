package com.proyectoiub.gui;

import com.iub.servicios.Servicios;
import com.proyectoiub.entidades.Aula;
import com.proyectoiub.entidades.Curso;
import com.proyectoiub.entidades.Profesor;
import com.proyectoiub.infraestructure.DatabaseConfig;

import javax.swing.JComboBox;
import javax.swing.JTextField;

public class CursoFormulario extends FormularioBase implements Recargable {
    private final JTextField idCurso = agregarCampo("ID curso:");
    private final JTextField nombreCurso = agregarCampo("Nombre curso:");
    private final JTextField creditos = agregarCampo("Creditos:");
    private final JComboBox<Profesor> profesor = agregarCombo("Profesor:");
    private final JComboBox<Aula> aula = agregarCombo("Aula:");

    public CursoFormulario() {
        super("Registrar curso");
        agregarBoton("Actualizar listas", this::cargarCombos);
        agregarBoton("Guardar curso", this::registrar);
        recargarDatos();
    }

    @Override
    public void recargarDatos() {
        try {
            cargarCombos();
        } catch (Exception ex) {
            mensajeError("No se pudieron cargar profesores y aulas: " + ex.getMessage());
        }
    }

    private void cargarCombos() throws Exception {
        try (DatabaseConfig db = new DatabaseConfig()) {
            profesor.setModel(modelo(db.getProfesorDao().queryForAll()));
            aula.setModel(modelo(db.getAulaDao().queryForAll()));
        }
    }

    private void registrar() throws Exception {
        Profesor profesorSeleccionado = (Profesor) profesor.getSelectedItem();
        Aula aulaSeleccionada = (Aula) aula.getSelectedItem();
        if (profesorSeleccionado == null) {
            throw new IllegalArgumentException("Primero registra un profesor.");
        }
        if (aulaSeleccionada == null) {
            throw new IllegalArgumentException("Primero registra un aula.");
        }

        int valorCreditos = entero(creditos, "Creditos");
        if (valorCreditos <= 0) {
            throw new IllegalArgumentException("Creditos debe ser mayor que cero.");
        }

        try (DatabaseConfig db = new DatabaseConfig()) {
            Curso curso = Servicios.crearCurso(
                    db.getCursoDao(),
                    texto(idCurso, "ID curso"),
                    texto(nombreCurso, "Nombre curso"),
                    valorCreditos,
                    profesorSeleccionado,
                    aulaSeleccionada
            );
            mensajeOk("Curso guardado: " + curso);
        }
        limpiar(idCurso, nombreCurso, creditos);
    }
}

