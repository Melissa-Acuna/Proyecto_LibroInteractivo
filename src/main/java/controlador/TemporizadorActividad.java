/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionListener;
import javax.swing.Timer;

/**
 *
 * @author Yirlani
 */
public class TemporizadorActividad {

    private int segundosRestantes;
    private Timer timer;

    public TemporizadorActividad(int segundos) {
        this.segundosRestantes = segundos;
    }

    public void iniciar(ActionListener evento) {

        detener();

        timer = new Timer(1000, e -> {

            if (segundosRestantes > 0) {
                segundosRestantes--;
            }

            evento.actionPerformed(e);

            if (segundosRestantes <= 0) {
                detener();
            }
        });

        timer.start();
    }

    public void detener() {

        if (timer != null) {
            timer.stop();
        }
    }

    public void reiniciar(int segundos) {

        detener();
        segundosRestantes = segundos;
    }

    public int getSegundosRestantes() {
        return segundosRestantes;
    }
    
    public String formatear() {
        int minutos = segundosRestantes / 60;
        int segundos = segundosRestantes % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }
}
