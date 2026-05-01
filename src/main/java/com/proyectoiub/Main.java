package com.proyectoiub;

import com.iub.servicios.Servicios;
import com.proyectoiub.entidades.Aula;
import com.proyectoiub.entidades.Curso;
import com.proyectoiub.entidades.Estudiante;
import com.proyectoiub.entidades.Profesor;
import com.proyectoiub.infraestructure.DatabaseConfig;

public class Main {
    public static void main(String[] args) throws Exception {
        try (DatabaseConfig dbConfig = new DatabaseConfig()) {
            long sufijo = System.currentTimeMillis() % 100000;

            Profesor profesor = Servicios.crearProfesor(
                    dbConfig.getProfesorDao(),
                    "Profesor Demo",
                    "P" + sufijo,
                    "profesor" + sufijo + "@demo.com",
                    "Diseno de software",
                    2500000
            );

            Estudiante estudiante = Servicios.crearEstudiante(
                    dbConfig.getEstudianteDao(),
                    "Estudiante Demo",
                    "E" + sufijo,
                    "estudiante" + sufijo + "@demo.com",
                    "MAT" + sufijo,
                    4.5
            );

            Aula aula = Servicios.crearAula(dbConfig.getAulaDao(), 101, 35, "Bloque A");
            Curso curso = Servicios.crearCurso(dbConfig.getCursoDao(), "CUR" + sufijo,
                    "Diseno y desarrollo de software", 3, profesor, aula);

            Servicios.crearHorario(dbConfig.getHorarioDao(), curso, "Lunes", "08:00", "10:00");
            Servicios.crearInscripcion(dbConfig.getInscripcionDao(), curso, estudiante);

            System.out.println("Todas las entidades del examen fueron guardadas con exito.");
        }
    }
}

