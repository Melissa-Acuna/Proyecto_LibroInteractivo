/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Yirlani
 */
public class PreguntaIdentificacion extends PreguntaFamilia {

    private String[] opciones;
    private String respuestaCorrecta;

    public PreguntaIdentificacion(String imagen, String enunciado, String[] opciones, String respuestaCorrecta) {
        super(imagen, enunciado);

        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
    }

    @Override
    public String[] getOpciones() {
        return opciones;
    }

    @Override
    public boolean verificarRespuesta(String respuesta) {
        return respuestaCorrecta.equalsIgnoreCase(respuesta);
    }
}
