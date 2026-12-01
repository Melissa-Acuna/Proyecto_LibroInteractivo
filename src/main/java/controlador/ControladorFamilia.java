/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import modelo.BancoPreguntasFamilia;
import modelo.PreguntaFamilia;
import vista.GUI_ActividadFamilia;
import vista.GUI_InfoLibro;
import vista.GUI_Menu;
import vista.GUI_Resultados;

/**
 *
 * @author Yirlani
 */
public class ControladorFamilia implements ActionListener {

    private GUI_Menu vistaMenu;
    private GUI_InfoLibro vistaLibro;
    private GUI_ActividadFamilia actFamilia;
    private GUI_Resultados resultados;

    private int preguntasTotales = 5;
    private int limiteTiempo = 60;

    private BancoPreguntasFamilia banco;
    private PreguntaFamilia[] preguntasAct;
    private boolean[] respuestas;
    private boolean[] buenasRespuestas;

    private TemporizadorActividad temporizador;
    private int indiceActual = 0;
    private int correctas = 0;
    private int incorrectas = 0;

    private boolean pregunta1 = false;
    private boolean pregunta2 = false;
    private boolean pregunta3 = false;
    private boolean pregunta4 = false;
    private boolean pregunta5 = false;

    public ControladorFamilia(GUI_Menu vistaMenu, GUI_InfoLibro vistaLibro, GUI_ActividadFamilia actFamilia, GUI_Resultados resultados, BancoPreguntasFamilia banco) {
        this.vistaMenu = vistaMenu;
        this.vistaLibro = vistaLibro;
        this.actFamilia = actFamilia;
        this.resultados = resultados;
        this.banco = banco;

        this.preguntasAct = new PreguntaFamilia[preguntasTotales];
        this.respuestas = new boolean[preguntasTotales];
        this.buenasRespuestas = new boolean[preguntasTotales];
        this.temporizador = new TemporizadorActividad(limiteTiempo);

        this.actFamilia.addButtonListener(this);
        this.resultados.addButtonListener(this);
        this.actFamilia.habilitarResultados(false);
    }

    public void cargarPreg() {
        ArrayList<PreguntaFamilia> dispo = new ArrayList<>();

        for (int cap = 0; cap < 2; cap++) {
            int cantidad = banco.getCantidadPreguntas(cap);
            for (int i = 0; i < cantidad; i++) {
                PreguntaFamilia p = banco.obtenerPregunta(cap, i);
                if (p != null) {
                    dispo.add(p);
                }
            }
        }

        Random random = new Random();
        int cargadas = 0;

        while (cargadas < preguntasTotales && !dispo.isEmpty()) {
            int indiceAleatorio = random.nextInt(dispo.size());
            preguntasAct[cargadas] = dispo.remove(indiceAleatorio);
            cargadas++;
        }
    }

    public void iniciarAct() {
        reiniciarPreg();
        cargarPreg();
        actualizarVista();
        iniciarTempo();

        actFamilia.setLocationRelativeTo(null);
        actFamilia.setVisible(true);
    }
    
    public void iniciarTempo() {
        temporizador.reiniciar(limiteTiempo);
        actFamilia.actualizarTiempo(temporizador.formatear());

        temporizador.iniciar(e -> {
            actFamilia.actualizarTiempo(temporizador.formatear());

            if (temporizador.getSegundosRestantes() <= 0) {
                actFamilia.bloquearOps();
                actFamilia.habilitarResultados(true);
                JOptionPane.showMessageDialog(actFamilia, "Time is up! You can view your results.");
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
                if (!respuestas[indiceActual] && temporizador.getSegundosRestantes() > 0) {
                    procesarResp(obtenerTxtBtn(e));
                    respuestas[indiceActual] = true;
                    actFamilia.bloquearOps();
                    verificarAct();
                }
                break;

            case "RESULTADOS":
                temporizador.detener();
                recalcularNota();
                resultados.mostrarResultados(correctas, incorrectas, preguntasTotales);
                actFamilia.setVisible(false);
                resultados.setLocationRelativeTo(null);
                resultados.setVisible(true);
                break;

            case "REGRESAR_ACTIVIDAD":
                temporizador.detener();
                actFamilia.setVisible(false);
                vistaLibro.setLocationRelativeTo(null);
                vistaLibro.setVisible(true);
                break;

            case "REGRESAR_RESULTADOS":
                resultados.setVisible(false);
                actFamilia.setLocationRelativeTo(null);
                actFamilia.setVisible(true);
                break;

            case "VOLVER AL MENU":
                temporizador.detener();
                actFamilia.setVisible(false);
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
        PreguntaFamilia pr = preguntasAct[indiceActual];

        if (pr != null) {
            actFamilia.mostrarPreg(
                    indiceActual,
                    preguntasTotales,
                    pr.getEnunciado(),
                    pr.getImagen(),
                    pr.getOpciones(),
                    respuestas[indiceActual] || temporizador.getSegundosRestantes() <= 0
            );
        }
    }

    public void procesarResp(String choseOp) {
        PreguntaFamilia pr = preguntasAct[indiceActual];

        if (pr != null && choseOp != null) {
            if (pr.verificarRespuesta(choseOp)) {
                buenasRespuestas [indiceActual]= true;
                correctas++;
                JOptionPane.showMessageDialog(actFamilia, "Correct!");
            } else {
                buenasRespuestas [indiceActual]= false;
                incorrectas++;
                JOptionPane.showMessageDialog(actFamilia, "Wrong Answer.");
            }
        }
    }

    public String obtenerTxtBtn(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            return ((JButton) e.getSource()).getText();
        }
        return e.getActionCommand();
    }
    
    public void recalcularNota () {
        correctas = 0;
        incorrectas = 0;

        for (int i = 0; i < preguntasTotales; i++) {
            if (respuestas[i]) {
                if (buenasRespuestas[i]) {
                    correctas++;
                } else {
                    incorrectas++;
                }
            }
        }
    }

    public void verificarAct() {
        int hechas = 0;
        recalcularNota();

        for (int i = 0; i < preguntasTotales; i++) {
            if (respuestas[i]) {
                hechas++;
            }
        }

        actFamilia.habilitarResultados(hechas == preguntasTotales);
    }

    public void reiniciarPreg() {
        indiceActual = 0;
        correctas = 0;
        incorrectas = 0;
        for (int i = 0; i < preguntasTotales; i++) {
            respuestas[i] = false;
            buenasRespuestas[i] = false;
        }
        actFamilia.habilitarResultados(false);
    }

}
