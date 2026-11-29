/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Yirlani
 */
public abstract class PreguntaFamilia {

    private String imagen;
    private String enunciado;

    public PreguntaFamilia(String imagen, String enunciado) {
        this.imagen = imagen;
        this.enunciado = enunciado;
    }

    public String getImagen() {
        return imagen;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public abstract String[] getOpciones();

    public abstract boolean verificarRespuesta(String respuesta);
}
