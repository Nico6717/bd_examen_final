package com.proyectoiub.entidades;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "estudiantes")
public class Estudiante extends Persona {
    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField(canBeNull = false, unique = true)
    private String matricula;

    @DatabaseField(canBeNull = false)
    private double promedio;

    public Estudiante() {
    }

    public Estudiante(String nombre, String identificacion, String email, String matricula, double promedio) {
        super(nombre, identificacion, email);
        this.matricula = matricula;
        this.promedio = promedio;
    }

    public Estudiante actualizarDatos(String nombre, String identificacion, String email, String matricula, double promedio) {
        setNombre(nombre);
        setIdentificacion(identificacion);
        setEmail(email);
        this.matricula = matricula;
        this.promedio = promedio;
        return this;
    }

    public String inscribirCurso() {
        return getNombre() + " fue inscrito correctamente.";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    @Override
    public String toString() {
        return getNombre() + " - " + matricula;
    }
}

