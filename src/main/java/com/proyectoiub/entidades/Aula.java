package com.proyectoiub.entidades;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "aulas")
public class Aula {
    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField(canBeNull = false)
    private int numero;

    @DatabaseField(canBeNull = false)
    private int capacidad;

    @DatabaseField(canBeNull = false)
    private String edificio;

    public Aula() {
    }

    public Aula(int numero, int capacidad, String edificio) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.edificio = edificio;
    }

    public Aula actualizarDatos(int numero, int capacidad, String edificio) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.edificio = edificio;
        return this;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public String getEdificio() {
        return edificio;
    }

    public void setEdificio(String edificio) {
        this.edificio = edificio;
    }

    @Override
    public String toString() {
        return edificio + " - Aula " + numero + " (" + capacidad + ")";
    }
}

