/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Yirlani
 */
public class BancoPreguntasFamilia {

    private PreguntaFamilia[][] preguntas = new PreguntaFamilia[2][4];

    public BancoPreguntasFamilia() {
        cargarPreguntas();
    }

    private void cargarPreguntas() {

        // CAPITULO 1: IMMEDIATE FAMILY
        preguntas[0][0] = new PreguntaIdentificacion(
                "/images/mother.png",
                "Who is she?",
                new String[]{"Mother", "Sister", "Aunt"},
                "Mother"
        );

        preguntas[0][1] = new PreguntaIdentificacion(
                "/images/father.png",
                "Who is he?",
                new String[]{"Uncle", "Father", "Brother"},
                "Father"
        );

        preguntas[0][2] = new PreguntaIdentificacion(
                "/images/brother.png",
                "Who is he?",
                new String[]{"Father", "Grandfather", "Brother"},
                "Brother"
        );

        preguntas[0][3] = new PreguntaIdentificacion(
                "/images/sister.png",
                "Who is she?",
                new String[]{"Sister", "Mother", "Aunt"},
                "Sister"
        );

        // CAPITULO 2: EXTENDED FAMILY
        preguntas[1][0] = new PreguntaIdentificacion(
                "/images/grandmother.png",
                "Who is she?",
                new String[]{"Mother", "Grandmother", "Aunt"},
                "Grandmother"
        );

        preguntas[1][1] = new PreguntaIdentificacion(
                "/images/grandfather.png",
                "Who is he?",
                new String[]{"Father", "Uncle", "Grandfather"},
                "Grandfather"
        );

        preguntas[1][2] = new PreguntaIdentificacion(
                "/images/aunt.png",
                "Who is she?",
                new String[]{"Sister", "Aunt", "Grandmother"},
                "Aunt"
        );

        preguntas[1][3] = new PreguntaIdentificacion(
                "/images/uncle.png",
                "Who is he?",
                new String[]{"Brother", "Father", "Uncle"},
                "Uncle"
        );
    }

    // Obtener una pregunta específica
    public PreguntaFamilia obtenerPregunta(int capitulo, int numero) {

        if (capitulo < 0 || capitulo >= preguntas.length
                || numero < 0 || numero >= preguntas[capitulo].length) {

            return null;
        }

        return preguntas[capitulo][numero];
    }

    // Obtener cantidad de preguntas de un capítulo
    public int getCantidadPreguntas(int capitulo) {

        if (capitulo < 0 || capitulo >= preguntas.length) {
            return 0;
        }

        return preguntas[capitulo].length;
    }
}
