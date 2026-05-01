package com.proyectoiub.entidades;

import com.j256.ormlite.field.DatabaseField;

public abstract class Persona {
    @DatabaseField(canBeNull = false)
    private String nombre;

    @DatabaseField(canBeNull = false, unique = true)
    private String identificacion;

    @DatabaseField(canBeNull = false)
    private String email;

    protected Persona() {
    }

    protected Persona(String nombre, String identificacion, String email) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

