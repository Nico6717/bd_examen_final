package com.proyectoiub.entidades;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "horarios")
public class Horario {
    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField(canBeNull = false)
    private String dia;

    @DatabaseField(canBeNull = false)
    private String horaInicio;

    @DatabaseField(canBeNull = false)
    private String horaFin;

    @DatabaseField(foreign = true, foreignAutoRefresh = true, canBeNull = false)
    private Curso curso;

    public Horario() {
    }

    public Horario(String dia, String horaInicio, String horaFin, Curso curso) {
        this.dia = dia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.curso = curso;
    }

    public Horario actualizarDatos(String dia, String horaInicio, String horaFin, Curso curso) {
        this.dia = dia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.curso = curso;
        return this;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    @Override
    public String toString() {
        return dia + " " + horaInicio + "-" + horaFin + " (" + curso + ")";
    }
}

