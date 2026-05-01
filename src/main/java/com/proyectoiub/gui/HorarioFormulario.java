package com.proyectoiub.gui;

import com.iub.servicios.Servicios;
import com.proyectoiub.entidades.Curso;
import com.proyectoiub.entidades.Horario;
import com.proyectoiub.infraestructure.DatabaseConfig;

import javax.swing.JComboBox;
import javax.swing.JTextField;

public class HorarioFormulario extends FormularioBase implements Recargable {
    private final JComboBox<Curso> curso = agregarCombo("Curso:");
    private final JTextField dia = agregarCampo("Dia:");
    private final JTextField horaInicio = agregarCampo("Hora inicio (HH:mm):");
    private final JTextField horaFin = agregarCampo("Hora fin (HH:mm):");

    public HorarioFormulario() {
        super("Registrar horario");
        agregarBoton("Actualizar cursos", this::cargarCursos);
        agregarBoton("Guardar horario", this::registrar);
        recargarDatos();
    }

    @Override
    public void recargarDatos() {
        try {
            cargarCursos();
        } catch (Exception ex) {
            mensajeError("No se pudieron cargar cursos: " + ex.getMessage());
        }
    }

    private void cargarCursos() throws Exception {
        try (DatabaseConfig db = new DatabaseConfig()) {
            curso.setModel(modelo(db.getCursoDao().queryForAll()));
        }
    }

    private void registrar() throws Exception {
        Curso cursoSeleccionado = (Curso) curso.getSelectedItem();
        if (cursoSeleccionado == null) {
            throw new IllegalArgumentException("Primero registra un curso.");
        }

        String inicio = hora(horaInicio, "Hora inicio");
        String fin = hora(horaFin, "Hora fin");
        if (inicio.compareTo(fin) >= 0) {
            throw new IllegalArgumentException("Hora inicio debe ser menor que hora fin.");
        }

        try (DatabaseConfig db = new DatabaseConfig()) {
            Horario horario = Servicios.crearHorario(
                    db.getHorarioDao(),
                    cursoSeleccionado,
                    texto(dia, "Dia"),
                    inicio,
                    fin
            );
            mensajeOk("Horario guardado: " + horario);
        }
        limpiar(dia, horaInicio, horaFin);
    }
}

