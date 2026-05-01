package com.iub.servicios;

import com.j256.ormlite.dao.Dao;
import com.proyectoiub.entidades.Aula;
import com.proyectoiub.entidades.Curso;
import com.proyectoiub.entidades.Estudiante;
import com.proyectoiub.entidades.Horario;
import com.proyectoiub.entidades.Inscripcion;
import com.proyectoiub.entidades.Profesor;

public class Servicios {
    public static Estudiante crearEstudiante(Dao<Estudiante, Integer> dao, String nombre, String identificacion,
                                             String email, String matricula, double promedio) throws Exception {
        Estudiante estudiante = new Estudiante(nombre, identificacion, email, matricula, promedio);
        dao.create(estudiante);
        return estudiante;
    }

    public static Profesor crearProfesor(Dao<Profesor, Integer> dao, String nombre, String identificacion,
                                         String email, String especialidad, double salario) throws Exception {
        Profesor profesor = new Profesor(nombre, identificacion, email, especialidad, salario);
        dao.create(profesor);
        return profesor;
    }

    public static Aula crearAula(Dao<Aula, Integer> dao, int numero, int capacidad, String edificio) throws Exception {
        Aula aula = new Aula(numero, capacidad, edificio);
        dao.create(aula);
        return aula;
    }

    public static Curso crearCurso(Dao<Curso, String> dao, String idCurso, String nombreCurso, int creditos,
                                   Profesor profesor, Aula aula) throws Exception {
        Curso curso = new Curso(idCurso, nombreCurso, creditos, profesor, aula);
        dao.create(curso);
        return curso;
    }

    public static Horario crearHorario(Dao<Horario, Integer> dao, Curso curso, String dia,
                                       String horaInicio, String horaFin) throws Exception {
        Horario horario = new Horario(dia, horaInicio, horaFin, curso);
        dao.create(horario);
        return horario;
    }

    public static Inscripcion crearInscripcion(Dao<Inscripcion, Integer> dao, Curso curso,
                                               Estudiante estudiante) throws Exception {
        Inscripcion inscripcion = new Inscripcion(curso, estudiante);
        dao.create(inscripcion);
        return inscripcion;
    }
}

