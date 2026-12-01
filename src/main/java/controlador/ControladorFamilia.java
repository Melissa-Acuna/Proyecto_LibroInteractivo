/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;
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

    private BancoPreguntasFamilia banco;
    private PreguntaFamilia[] preguntasAct;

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

        this.actFamilia.addButtonListener(this);
        this.resultados.addButtonListener(this);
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

    public void iniciar() {

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void reiniciarPreg () {
        correctas = 0;
        incorrectas = 0;

        pregunta1 = false;
        pregunta2 = false;
        pregunta3 = false;
        pregunta4 = false;
        pregunta5 = false;
        
//        actFamilia.reiniciarAct();
    }

}
