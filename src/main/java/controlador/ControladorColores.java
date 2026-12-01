/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.Libro;
import vista.GUI_ActividadColores;
import vista.GUI_InfoLibro;
import vista.GUI_Menu;
import vista.GUI_Resultados;

/**
 *
 * @author Yirlani Melissa Acuña C10057
 */
public class ControladorColores implements ActionListener {

    // Contadores de respuestas
    private int respuestasCorrectas = 0;
    private int respuestasIncorrectas = 0;

    // Control de preguntas respondidas
    private boolean pregunta1Respondida = false;
    private boolean pregunta2Respondida = false;
    private boolean pregunta3Respondida = false;
    private TemporizadorActividad temporizador;
    private int limiteTiempo = 60;

    // Vistas
    private GUI_Menu vistaMenu;
    private GUI_ActividadColores actividadColores;
    private GUI_Resultados resultados;
    private GUI_InfoLibro vistaLibro;

    public ControladorColores(Libro modelo, GUI_Menu vistaMenu,
            GUI_ActividadColores actividadColores,
            GUI_Resultados resultados, GUI_InfoLibro vistaLibro) {

        this.vistaMenu = vistaMenu;
        this.actividadColores = actividadColores;
        this.resultados = resultados;
        this.vistaLibro = vistaLibro;
        this.temporizador = new TemporizadorActividad(limiteTiempo);

        actividadColores.addButtonListener(this);
        resultados.addButtonListener(this);

        actividadColores.habilitarSiguiente(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        switch (op) {

            case "ACTIVIDAD":
                iniciarActividad();

                break;

            case "RESULTADOS":
                temporizador.detener();
                resultados.mostrarResultados(
                        respuestasCorrectas,
                        respuestasIncorrectas
                );

                actividadColores.setVisible(false);
                resultados.setLocationRelativeTo(null);
                resultados.setVisible(true);
                break;

            case "REGRESAR_ACTIVIDAD":
                temporizador.detener();
                actividadColores.setVisible(false);
                vistaLibro.setVisible(true);
                break;

            case "REGRESAR_RESULTADOS":
                resultados.setVisible(false);
                actividadColores.setVisible(true);
                break;

            case "VOLVER AL MENU":
                temporizador.detener();
                actividadColores.setVisible(false);
                resultados.setVisible(false);
                vistaLibro.setVisible(false);

                vistaMenu.setLocationRelativeTo(null);
                vistaMenu.setVisible(true);
                break;

            case "SALIR":
                temporizador.detener();
                System.exit(0);
                break;

            // Pregunta 1: Orange
            case "NARANJA_CORRECTO":
                if (!pregunta1Respondida) {
                    respuestasCorrectas++;
                    pregunta1Respondida = true;

                    actividadColores.bloquearPregunta(1);
                    verificarActividad();
                }
                break;

            case "NARANJA_INCORRECTO":
                if (!pregunta1Respondida) {
                    respuestasIncorrectas++;
                    pregunta1Respondida = true;

                    actividadColores.bloquearPregunta(1);
                    verificarActividad();
                }
                break;

            // Pregunta 2: Green
            case "VERDE_CORRECTO":
                if (!pregunta2Respondida) {
                    respuestasCorrectas++;
                    pregunta2Respondida = true;

                    actividadColores.bloquearPregunta(2);
                    verificarActividad();
                }
                break;

            case "VERDE_INCORRECTO":
                if (!pregunta2Respondida) {
                    respuestasIncorrectas++;
                    pregunta2Respondida = true;

                    actividadColores.bloquearPregunta(2);
                    verificarActividad();
                }
                break;

            // Pregunta 3: Purple
            case "MORADO_CORRECTO":
                if (!pregunta3Respondida) {
                    respuestasCorrectas++;
                    pregunta3Respondida = true;

                    actividadColores.bloquearPregunta(3);
                    verificarActividad();
                }
                break;

            case "MORADO_INCORRECTO":
                if (!pregunta3Respondida) {
                    respuestasIncorrectas++;
                    pregunta3Respondida = true;

                    actividadColores.bloquearPregunta(3);
                    verificarActividad();
                }
                break;
        }
    }

    public void iniciarTempo() {
        temporizador.reiniciar(limiteTiempo);
        actividadColores.actualizarTiempo(temporizador.formatear());
        temporizador.iniciar(e -> {

            actividadColores.actualizarTiempo(temporizador.formatear());

            if (temporizador.getSegundosRestantes() <= 0) {
                actividadColores.bloquearActividad();
                actividadColores.habilitarSiguiente(true);

                JOptionPane.showMessageDialog(actividadColores, "Time is up! You can view your results.");
            }
        });
    }

    // Inicia o reinicia la actividad
    public void iniciarActividad() {

        respuestasCorrectas = 0;
        respuestasIncorrectas = 0;

        pregunta1Respondida = false;
        pregunta2Respondida = false;
        pregunta3Respondida = false;

        actividadColores.reiniciarActividad();
        actividadColores.habilitarSiguiente(false);

        vistaLibro.setVisible(false);
        resultados.setVisible(false);

        iniciarTempo();

        actividadColores.setLocationRelativeTo(null);
        actividadColores.setVisible(true);
    }

    // Verifica si todas las preguntas fueron respondidas
    private void verificarActividad() {

        if (pregunta1Respondida
                && pregunta2Respondida
                && pregunta3Respondida) {

            actividadColores.habilitarSiguiente(true);
        }
    }
}
