package com.proyectoiub.entidades;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "profesores")
public class Profesor extends Persona {
    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField(canBeNull = false)
    private String especialidad;

    @DatabaseField(canBeNull = false)
    private double salario;

    public Profesor() {
    }

    public Profesor(String nombre, String identificacion, String email, String especialidad, double salario) {
        super(nombre, identificacion, email);
        this.especialidad = especialidad;
        this.salario = salario;
    }

    public Profesor actualizarDatos(String nombre, String identificacion, String email, String especialidad, double salario) {
        setNombre(nombre);
        setIdentificacion(identificacion);
        setEmail(email);
        this.especialidad = especialidad;
        this.salario = salario;
        return this;
    }

    public String dictarClase() {
        return getNombre() + " esta dictando clase.";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return getNombre() + " - " + getIdentificacion();
    }
}

