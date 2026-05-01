package com.proyectoiub.gui;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.UIManager;
import java.awt.BorderLayout;
import java.awt.Component;

public class Main extends JFrame {
    public Main() {
        setTitle("Examen final - ORMLite");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Estudiantes", new EstudianteFormulario());
        pestanas.addTab("Profesores", new ProfesorFormulario());
        pestanas.addTab("Aulas", new AulaFormulario());
        pestanas.addTab("Cursos", new CursoFormulario());
        pestanas.addTab("Horarios", new HorarioFormulario());
        pestanas.addTab("Inscripciones", new InscripcionFormulario());
        pestanas.addChangeListener(e -> {
            Component seleccionado = pestanas.getSelectedComponent();
            if (seleccionado instanceof Recargable) {
                ((Recargable) seleccionado).recargarDatos();
            }
        });

        add(pestanas, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        java.awt.EventQueue.invokeLater(() -> new Main().setVisible(true));
    }
}

