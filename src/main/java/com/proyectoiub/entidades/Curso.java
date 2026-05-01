package com.proyectoiub.entidades;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "cursos")
public class Curso {
    @DatabaseField(id = true, canBeNull = false)
    private String idCurso;

    @DatabaseField(canBeNull = false)
    private String nombreCurso;

    @DatabaseField(canBeNull = false)
    private int creditos;

    @DatabaseField(foreign = true, foreignAutoRefresh = true, canBeNull = false)
    private Profesor profesor;

    @DatabaseField(foreign = true, foreignAutoRefresh = true, canBeNull = false)
    private Aula aula;

    public Curso() {
    }

    public Curso(String idCurso, String nombreCurso, int creditos, Profesor profesor, Aula aula) {
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.creditos = creditos;
        this.profesor = profesor;
        this.aula = aula;
    }

    public Curso actualizarDatos(String idCurso, String nombreCurso, int creditos, Profesor profesor, Aula aula) {
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.creditos = creditos;
        this.profesor = profesor;
        this.aula = aula;
        return this;
    }

    public String getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(String idCurso) {
        this.idCurso = idCurso;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Aula getAula() {
        return aula;
    }

    public void setAula(Aula aula) {
        this.aula = aula;
    }

    @Override
    public String toString() {
        return idCurso + " - " + nombreCurso;
    }
}

