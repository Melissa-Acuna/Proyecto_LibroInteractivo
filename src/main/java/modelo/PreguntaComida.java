/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.List;

/**
 * Pregunta de la actividad de comida: un plato costarricense, 5 ingredientes
 * posibles y 2 de ellos son los correctos.
 *
 * @author Yirlani
 */
public class PreguntaComida {

    private String plato;
    private String imagen;
    private String enunciado;
    private String[] opciones;
    private String[] correctas;

    public PreguntaComida(String plato, String imagen, String enunciado, String[] opciones, String[] correctas) {
        this.plato = plato;
        this.imagen = imagen;
        this.enunciado = enunciado;
        this.opciones = opciones;
        this.correctas = correctas;
    }

    public String getPlato() {
        return plato;
    }

    public String getImagen() {
        return imagen;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String[] getOpciones() {
        return opciones;
    }

    public String[] getCorrectas() {
        return correctas;
    }

    // Indica si un ingrediente es una de las respuestas correctas
    public boolean esCorrecta(String ingrediente) {
        for (int i = 0; i < correctas.length; i++) {
            if (correctas[i].equalsIgnoreCase(ingrediente)) {
                return true;
            }
        }
        return false;
    }

    // La respuesta es correcta solo si se eligieron los 2 ingredientes correctos
    public boolean verificarRespuestas(List<String> elegidas) {
        if (elegidas == null || elegidas.size() != correctas.length) {
            return false;
        }

        for (int i = 0; i < elegidas.size(); i++) {
            if (!esCorrecta(elegidas.get(i))) {
                return false;
            }
        }
        return true;
    }
}
