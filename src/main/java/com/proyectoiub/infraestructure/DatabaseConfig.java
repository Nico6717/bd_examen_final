package com.proyectoiub.infraestructure;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.table.TableUtils;
import com.proyectoiub.entidades.Aula;
import com.proyectoiub.entidades.Curso;
import com.proyectoiub.entidades.Estudiante;
import com.proyectoiub.entidades.Horario;
import com.proyectoiub.entidades.Inscripcion;
import com.proyectoiub.entidades.Profesor;

public class DatabaseConfig implements AutoCloseable {
    private JdbcConnectionSource conexion;
    private Dao<Estudiante, Integer> estudianteDao;
    private Dao<Profesor, Integer> profesorDao;
    private Dao<Aula, Integer> aulaDao;
    private Dao<Curso, String> cursoDao;
    private Dao<Horario, Integer> horarioDao;
    private Dao<Inscripcion, Integer> inscripcionDao;

    public DatabaseConfig() throws Exception {
        inicializarConexion();
        crearTablas();
        crearDAOs();
    }

    private void inicializarConexion() throws Exception {
        String url = "jdbc:sqlite:bd_examen_final.db";
        this.conexion = new JdbcConnectionSource(url);
    }

    private void crearTablas() throws Exception {
        TableUtils.createTableIfNotExists(conexion, Estudiante.class);
        TableUtils.createTableIfNotExists(conexion, Profesor.class);
        TableUtils.createTableIfNotExists(conexion, Aula.class);
        TableUtils.createTableIfNotExists(conexion, Curso.class);
        TableUtils.createTableIfNotExists(conexion, Horario.class);
        TableUtils.createTableIfNotExists(conexion, Inscripcion.class);
    }

    private void crearDAOs() throws Exception {
        this.estudianteDao = DaoManager.createDao(conexion, Estudiante.class);
        this.profesorDao = DaoManager.createDao(conexion, Profesor.class);
        this.aulaDao = DaoManager.createDao(conexion, Aula.class);
        this.cursoDao = DaoManager.createDao(conexion, Curso.class);
        this.horarioDao = DaoManager.createDao(conexion, Horario.class);
        this.inscripcionDao = DaoManager.createDao(conexion, Inscripcion.class);
    }

    public Dao<Estudiante, Integer> getEstudianteDao() {
        return estudianteDao;
    }

    public Dao<Profesor, Integer> getProfesorDao() {
        return profesorDao;
    }

    public Dao<Aula, Integer> getAulaDao() {
        return aulaDao;
    }

    public Dao<Curso, String> getCursoDao() {
        return cursoDao;
    }

    public Dao<Horario, Integer> getHorarioDao() {
        return horarioDao;
    }

    public Dao<Inscripcion, Integer> getInscripcionDao() {
        return inscripcionDao;
    }

    public JdbcConnectionSource getConexion() {
        return conexion;
    }

    public void cerrar() throws Exception {
        if (conexion != null) {
            conexion.close();
        }
    }

    @Override
    public void close() throws Exception {
        cerrar();
    }
}

