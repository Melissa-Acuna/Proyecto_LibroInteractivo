/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import modelo.BancoPreguntasComida;
import modelo.PreguntaComida;
import vista.GUI_ActividadComida;
import vista.GUI_InfoLibro;
import vista.GUI_Menu;
import vista.GUI_Resultados;

/**
 *
 * @author Yirlani
 */
public class ControladorComida implements ActionListener {

    private GUI_Menu vistaMenu;
    private GUI_InfoLibro vistaLibro;
    private GUI_ActividadComida actComida;
    private GUI_Resultados resultados;

    private int preguntasTotales = 0;
    private int limiteTiempo = 90;

    private BancoPreguntasComida banco;
    private PreguntaComida[] preguntasAct;
    private String[][] opcionesAct;
    private ArrayList<ArrayList<String>> elegidas;
    private boolean[] respuestas;
    private boolean[] buenasRespuestas;

    private TemporizadorActividad temporizador;
    private int indiceActual = 0;
    private int correctas = 0;
    private int incorrectas = 0;

    public ControladorComida(GUI_Menu vistaMenu, GUI_InfoLibro vistaLibro, GUI_ActividadComida actComida, GUI_Resultados resultados, BancoPreguntasComida banco) {
        this.vistaMenu = vistaMenu;
        this.vistaLibro = vistaLibro;
        this.actComida = actComida;
        this.resultados = resultados;
        this.banco = banco;

        this.temporizador = new TemporizadorActividad(limiteTiempo);

        this.actComida.addButtonListener(this);
        this.actComida.habilitarResultados(false);
    }

    // Elige un plato de cada tipo (con una variante al azar), mezcla el orden
    // de las preguntas y el orden de los ingredientes de cada una
    public void cargarPreg() {
        Random random = new Random();
        ArrayList<PreguntaComida> seleccion = new ArrayList<>();

        for (int plato = 0; plato < banco.getCantidadPlatos(); plato++) {
            int variantes = banco.getCantidadVariantes(plato);

            if (variantes > 0) {
                PreguntaComida p = banco.obtenerPregunta(plato, random.nextInt(variantes));
                if (p != null) {
                    seleccion.add(p);
                }
            }
        }

        Collections.shuffle(seleccion, random);

        preguntasTotales = seleccion.size();
        preguntasAct = new PreguntaComida[preguntasTotales];
        opcionesAct = new String[preguntasTotales][];

        for (int i = 0; i < preguntasTotales; i++) {
            preguntasAct[i] = seleccion.get(i);

            ArrayList<String> ingredientes = new ArrayList<>(Arrays.asList(preguntasAct[i].getOpciones()));
            Collections.shuffle(ingredientes, random);
            opcionesAct[i] = ingredientes.toArray(new String[0]);
        }
    }

    public void iniciarAct() {
        cargarPreg();
        reiniciarPreg();

        if (preguntasTotales == 0) {
            JOptionPane.showMessageDialog(vistaLibro, "There are no questions for this activity.");
            vistaLibro.setLocationRelativeTo(null);
            vistaLibro.setVisible(true);
            return;
        }

        actualizarVista();
        iniciarTempo();

        actComida.setLocationRelativeTo(null);
        actComida.setVisible(true);
    }

    public void iniciarTempo() {
        temporizador.reiniciar(limiteTiempo);
        actComida.actualizarTiempo(temporizador.formatear());

        temporizador.iniciar(e -> {
            actComida.actualizarTiempo(temporizador.formatear());

            if (temporizador.getSegundosRestantes() <= 0) {
                actComida.bloquearOps();
                actComida.habilitarResultados(true);
                JOptionPane.showMessageDialog(actComida, "Time is up! You can view your results.");
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String opcion = e.getActionCommand();

        switch (opcion) {
            case "PREGUNTA ANTERIOR":
                if (indiceActual > 0) {
                    indiceActual--;
                    actualizarVista();
                }
                break;

            case "SIGUIENTE PREGUNTA":
                if (indiceActual < preguntasTotales - 1) {
                    indiceActual++;
                    actualizarVista();
                }
                break;

            case "RESPUESTA":
                seleccionarIngrediente(obtenerTxtBtn(e));
                break;

            case "RESULTADOS":
                temporizador.detener();
                recalcularNota();
                resultados.mostrarResultados(correctas, incorrectas, preguntasTotales);
                actComida.setVisible(false);
                resultados.setLocationRelativeTo(null);
                resultados.setVisible(true);
                break;

            case "REGRESAR_ACTIVIDAD":
                temporizador.detener();
                actComida.setVisible(false);
                vistaLibro.setLocationRelativeTo(null);
                vistaLibro.setVisible(true);
                break;

            case "REGRESAR_RESULTADOS":
                resultados.setVisible(false);
                actComida.setLocationRelativeTo(null);
                actComida.setVisible(true);
                break;

            case "VOLVER AL MENU":
                temporizador.detener();
                actComida.setVisible(false);
                resultados.setVisible(false);
                vistaMenu.setLocationRelativeTo(null);
                vistaMenu.setVisible(true);
                break;

            case "SALIR":
                temporizador.detener();
                System.exit(0);
                break;
        }
    }

    public void actualizarVista() {
        PreguntaComida pr = preguntasAct[indiceActual];

        if (pr != null) {
            boolean bloqueada = respuestas[indiceActual] || temporizador.getSegundosRestantes() <= 0;

            actComida.mostrarPreg(
                    indiceActual,
                    preguntasTotales,
                    pr.getEnunciado(),
                    pr.getImagen(),
                    opcionesAct[indiceActual],
                    bloqueada,
                    elegidas.get(indiceActual)
            );
        }
    }

    // Cada clic elige un ingrediente (queda bloqueado). Al elegir el segundo se corrige la pregunta
    public void seleccionarIngrediente(String ingrediente) {
        if (ingrediente == null || respuestas[indiceActual] || temporizador.getSegundosRestantes() <= 0) {
            return;
        }

        PreguntaComida pr = preguntasAct[indiceActual];
        ArrayList<String> seleccion = elegidas.get(indiceActual);

        if (seleccion.contains(ingrediente) || seleccion.size() >= pr.getCorrectas().length) {
            return;
        }

        seleccion.add(ingrediente);

        if (seleccion.size() == pr.getCorrectas().length) {
            respuestas[indiceActual] = true;
            actualizarVista();
            procesarResp();
            verificarAct();
        } else {
            actualizarVista();
        }
    }

    public void procesarResp() {
        PreguntaComida pr = preguntasAct[indiceActual];

        if (pr.verificarRespuestas(elegidas.get(indiceActual))) {
            buenasRespuestas[indiceActual] = true;
            JOptionPane.showMessageDialog(actComida, "Correct!");
        } else {
            buenasRespuestas[indiceActual] = false;
            JOptionPane.showMessageDialog(actComida, "Wrong Answer.");
        }
    }

    public String obtenerTxtBtn(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            return ((JButton) e.getSource()).getText();
        }
        return e.getActionCommand();
    }

    // Las preguntas sin responder (por ejemplo si se acabó el tiempo) cuentan como incorrectas
    public void recalcularNota() {
        correctas = 0;

        for (int i = 0; i < preguntasTotales; i++) {
            if (respuestas[i] && buenasRespuestas[i]) {
                correctas++;
            }
        }

        incorrectas = preguntasTotales - correctas;
    }

    public void verificarAct() {
        int hechas = 0;
        recalcularNota();

        for (int i = 0; i < preguntasTotales; i++) {
            if (respuestas[i]) {
                hechas++;
            }
        }

        actComida.habilitarResultados(hechas == preguntasTotales);
    }

    public void reiniciarPreg() {
        indiceActual = 0;
        correctas = 0;
        incorrectas = 0;

        respuestas = new boolean[preguntasTotales];
        buenasRespuestas = new boolean[preguntasTotales];
        elegidas = new ArrayList<>();

        for (int i = 0; i < preguntasTotales; i++) {
            elegidas.add(new ArrayList<>());
        }

        actComida.habilitarResultados(false);
    }


}
