/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 * Banco de preguntas de la actividad de comida. Hay 4 platos y cada plato tiene
 * 2 variantes de pregunta, con distintos ingredientes correctos. Los
 * ingredientes correctos salen de las páginas del capítulo FOOD.
 *
 * @author Yirlani
 */
public class BancoPreguntasComida {

    private PreguntaComida[][] preguntas = new PreguntaComida[4][1];

    public BancoPreguntasComida() {
        cargarPreguntas();
    }

    private void cargarPreguntas() {

        // PLATO 1: GALLO PINTO (Rice, Beans, Onion, Sweet Pepper)
        preguntas[0][0] = new PreguntaComida(
                "Gallo Pinto",
                "/images/GalloPinto.png",
                "Which 2 ingredients does Gallo Pinto have?",
                new String[]{"Rice", "Beans", "Apple", "Cheese", "Banana"},
                new String[]{"Rice", "Beans"}
        );

        // PLATO 2: OLLA DE CARNE (Beef meat, Sweet Corn, Garlic, Sweet Potato,
        // Cabbage, Sweet Pepper, Potato, Squash, Celery, Carrot, Coriander)
        preguntas[1][0] = new PreguntaComida(
                "Olla de Carne",
                "/images/OllaCarne.png",
                "Which 2 ingredients does Olla de Carne have?",
                new String[]{"Beef meat", "Cabbage", "Chocolate", "Cheese", "Apple"},
                new String[]{"Beef meat", "Cabbage"}
        );

        // PLATO 3: CASADO (Rice, Beans, Meat, Plantains, Lettuce, Tomato,
        // Cucumber, Carrot)
        preguntas[2][0] = new PreguntaComida(
                "Casado",
                "/images/Casado.png",
                "Which 2 ingredients does Casado have?",
                new String[]{"Plantains", "Tomato", "Milk", "Apple", "Cheese"},
                new String[]{"Plantains", "Tomato"}
        );

        // PLATO 4: SOPA NEGRA (Beans, Eggs, Onion, Sweet Pepper, Coriander, Garlic)
        preguntas[3][0] = new PreguntaComida(
                "Sopa Negra",
                "/images/SopaNegra.png",
                "Which 2 ingredients does Sopa Negra have?",
                new String[]{"Beans", "Eggs", "Apple", "Chocolate", "Strawberry"},
                new String[]{"Beans", "Eggs"}
        );

    }

    // Obtener una pregunta específica de un plato
    public PreguntaComida obtenerPregunta(int plato, int variante) {

        if (plato < 0 || plato >= preguntas.length
                || variante < 0 || variante >= preguntas[plato].length) {

            return null;
        }

        return preguntas[plato][variante];
    }

    // Cantidad de platos del banco
    public int getCantidadPlatos() {
        return preguntas.length;
    }

    // Cantidad de variantes de pregunta de un plato
    public int getCantidadVariantes(int plato) {

        if (plato < 0 || plato >= preguntas.length) {
            return 0;
        }

        return preguntas[plato].length;
    }
}
