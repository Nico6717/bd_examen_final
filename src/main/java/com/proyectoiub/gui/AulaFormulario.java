package com.proyectoiub.gui;

import com.iub.servicios.Servicios;
import com.proyectoiub.entidades.Aula;
import com.proyectoiub.infraestructure.DatabaseConfig;

import javax.swing.JTextField;

public class AulaFormulario extends FormularioBase {
    private final JTextField numero = agregarCampo("Numero:");
    private final JTextField capacidad = agregarCampo("Capacidad:");
    private final JTextField edificio = agregarCampo("Edificio:");

    public AulaFormulario() {
        super("Registrar aula");
        agregarBoton("Guardar aula", this::registrar);
    }

    private void registrar() throws Exception {
        int valorCapacidad = entero(capacidad, "Capacidad");
        if (valorCapacidad <= 0) {
            throw new IllegalArgumentException("Capacidad debe ser mayor que cero.");
        }

        try (DatabaseConfig db = new DatabaseConfig()) {
            Aula aula = Servicios.crearAula(
                    db.getAulaDao(),
                    entero(numero, "Numero"),
                    valorCapacidad,
                    texto(edificio, "Edificio")
            );
            mensajeOk("Aula guardada con ID: " + aula.getId());
        }
        limpiar(numero, capacidad, edificio);
    }
}

