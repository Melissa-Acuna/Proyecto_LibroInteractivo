/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import modelo.BancoPreguntasComida;
import modelo.BancoPreguntasFamilia;
import modelo.Libro;
import modelo.Pagina;
import vista.GUI_ActividadColores;
import vista.GUI_Menu;
import vista.GUI_Resultados;
import modelo.PaginaInformativa;
import modelo.PaginaActividad;
import vista.GUI_ActividadComida;
import vista.GUI_ActividadFamilia;
import vista.GUI_InfoLibro;
import vista.GUI_Portada;

/**
 *
 * @author Yirlani Melissa Acuña C10057
 */
public class ControladorSistema implements ActionListener {

    private ArrayList<Integer> indiceTemas;
    private int posicion;
    private String temaActual;

    private Libro modelo;
    private ControladorColores controladorColores;
    private ControladorFamilia controladorFamilia;
    private ControladorComida controladorComida;
    private BancoPreguntasFamilia banco;
    private BancoPreguntasComida bancoComida;

    // Vistas
    private GUI_Menu vista;
    private GUI_Portada portada;
    private GUI_InfoLibro vistaLibro;
    private GUI_ActividadColores vistaActividad;
    private GUI_Resultados vistaResultados;
    private GUI_ActividadFamilia vistaActFamilia;
    private GUI_ActividadComida vistaActComida;

    public ControladorSistema() {

        modelo = new Libro();
        vista = new GUI_Menu();
        portada = new GUI_Portada();
        vistaLibro = new GUI_InfoLibro();
        banco = new BancoPreguntasFamilia();
        bancoComida = new BancoPreguntasComida();
        vistaActividad = new GUI_ActividadColores();
        vistaActFamilia = new GUI_ActividadFamilia();
        vistaActComida = new GUI_ActividadComida();
        vistaResultados = new GUI_Resultados();

        indiceTemas = new ArrayList<>();
        posicion = 0;
        temaActual = "";

        prepararLibro();
        configurarControladores();

        vista.addMenuListener(this);
        portada.addButtonListener(this);
        vistaLibro.addButtonListener(this);

    }

    public void configurarControladores() {
        controladorColores = new ControladorColores(
                modelo,
                vista,
                vistaActividad,
                vistaResultados,
                vistaLibro
        );

        controladorFamilia = new ControladorFamilia(
                vista,
                vistaLibro,
                vistaActFamilia,
                vistaResultados,
                banco
        );
        controladorComida = new ControladorComida(
                vista,
                vistaLibro,
                vistaActComida,
                vistaResultados,
                bancoComida
        );
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        switch (op) {

            case "MENU":
                portada.setVisible(false);
                vista.setLocationRelativeTo(null);
                vista.setVisible(true);
                break;

            case "COLORES":
                abrirTema("COLORS");
                break;

            case "FAMILIA":
                abrirTema("FAMILY");
                break;

            case "COMIDA":
                abrirTema("FOOD");
                break;

            case "SIGUIENTE":
                continuar();
                break;

            case "REGRESAR":
                retroceder();
                break;

            case "VOLVER AL MENU":
                vistaLibro.setVisible(false);
                vista.setLocationRelativeTo(null);
                vista.setVisible(true);
                break;

            case "SALIR":
                System.exit(0);
                break;
        }
    }

    public void iniciar() {

        portada.setLocationRelativeTo(null);
        portada.setVisible(true);
    }

    // Busca y abre las páginas de un capítulo
    private void abrirTema(String tema) {
        indiceTemas.clear();

        int indice = modelo.buscarIndicePaginaPorTema(tema, 0);

        while (indice != -1) {
            indiceTemas.add(indice);
            indice = modelo.buscarIndicePaginaPorTema(
                    tema,
                    indice + 1
            );
        }

        if (indiceTemas.isEmpty()) {
            JOptionPane.showMessageDialog(
                    vista,
                    "There are no pages registered for this chapter."
            );
            return;
        }

        temaActual = tema;
        posicion = 0;

        vista.setVisible(false);

        vistaLibro.setLocationRelativeTo(null);
        vistaLibro.setVisible(true);

        mostrarPaginaActual();
    }

    // Decide si debe avanzar de página o abrir una actividad
    private void continuar() {

        if (indiceTemas.isEmpty()) {
            return;
        }

        int indiceReal = indiceTemas.get(posicion);
        Pagina pagina = modelo.obtenerPagina(indiceReal);

        if (pagina instanceof PaginaActividad) {
            vistaLibro.setVisible(false);
            if (temaActual.equals("COLORS")) {
                vistaResultados.addButtonListener(controladorColores);
                controladorColores.iniciarActividad();
            } else if (temaActual.equals("FAMILY")) {
                vistaResultados.addButtonListener(controladorFamilia);
                controladorFamilia.iniciarAct();
            } else if (temaActual.equals("FOOD")) {
                vistaResultados.addButtonListener(controladorComida);
                controladorComida.iniciarAct();
            }
        } else {
            avanzar();
        }
    }

    // Avanza a la siguiente página
    private void avanzar() {

        if (posicion < indiceTemas.size() - 1) {

            posicion++;
            mostrarPaginaActual();
        }
    }

    // Regresa a la página anterior
    private void retroceder() {

        if (posicion > 0) {

            posicion--;
            mostrarPaginaActual();

        } else {

            vistaLibro.setVisible(false);
            vista.setLocationRelativeTo(null);
            vista.setVisible(true);
        }
    }

    // Muestra la página actual
// Muestra la página actual
    private void mostrarPaginaActual() {

        int indiceReal = indiceTemas.get(posicion);

        Pagina pagina = modelo.obtenerPagina(indiceReal);

        if (pagina != null) {

            String imagen = "";

            // Imagenes del capitulo COLORS
            if (temaActual.equals("COLORS")) {

                if (pagina.getTitulo().equals("Primary Colors")) {
                    imagen = "/images/colores 1.png";

                } else if (pagina.getTitulo().equals("Secondary Colors")) {
                    imagen = "/images/colores2.png";
                }
            } // Imagenes del capitulo FAMILY
            else if (temaActual.equals("FAMILY")) {

                if (pagina.getTitulo().equals("Immediate Family")) {
                    imagen = "/images/familia 1.png";

                } else if (pagina.getTitulo().equals("Extended Family")) {
                    imagen = "/images/familia2.png";
                }
            }
            if (temaActual.equals("FOOD")) {
                if (pagina.getTitulo().equals("Types of Food")) {
                    imagen = "/images/Comida1.png";
                } else if (pagina.getTitulo().equals("Costa Rican Food")) {
                    imagen = "/images/Comida2.png";
                }
                if (pagina.getTitulo().equals("Gallo Pinto")) {
                    imagen = "/images/GalloPinto.png";
                } else if (pagina.getTitulo().equals("Olla de Carne")) {
                    imagen = "/images/OllaCarne.png";
                }
                if (pagina.getTitulo().equals("Casado")) {
                    imagen = "/images/Casado.png";
                } else if (pagina.getTitulo().equals("Sopa Negra")) {
                    imagen = "/images/SopaNegra.png";
                }

            }

            vistaLibro.mostrarPaginas(
                    pagina.getTitulo(),
                    pagina.mostrarContenido(),
                    imagen
            );

            boolean haySiguiente
                    = posicion < indiceTemas.size() - 1
                    || pagina instanceof PaginaActividad;

            vistaLibro.habilitarSiguiente(haySiguiente);
        }
    }

    // Registra las páginas del libro
    private void prepararLibro() {

        // CAPITULO: COLORS
        modelo.agregarPagina(new PaginaInformativa(
                "COLORS",
                "Primary Colors",
                1,
                "There are lots of colors in the world, the sky has colors, gardens have lots more and people do to."
                + " Even if there are too many to even count we know their name and how they work."
                + " The Primary Colors are Red, Blue and Yellow. They cannot be made with any other color."
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "COLORS",
                "Secondary Colors",
                2,
                "When mixing two primary colors we can make secondary colors: Red + Yellow = Orange, Blue + Yellow = Green, Blue + Red = Purple."
                + " This is how our beautiful world can have flowers in every tone, trees with differents leaves, bugs and many more."
        ));

        modelo.agregarPagina(new PaginaActividad(
                "COLORS",
                "Practice",
                3,
                "Identify which primary colors form each secondary color."
        ));

        // CAPITULO: FAMILY
        modelo.agregarPagina(new PaginaInformativa(
                "FAMILY",
                "Immediate Family",
                1,
                "There are lots of differents families, some families are big and some are small."
                + " Some families are loud and some are not, but we know every family is important in their own form."
                + " Mother, father, brother, and sister are members of the immediate family."
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "FAMILY",
                "Extended Family",
                2,
                "When families grow some of their members change roles, some are old and others are not."
                + " Grandmother, grandfather, aunt, uncle, and cousin are part of the extended family."
        ));

        modelo.agregarPagina(new PaginaActividad(
                "FAMILY",
                "Practice",
                3,
                "Practice identifying family members and their relationships."
        ));

        // CAPITULO: FOOD
        modelo.agregarPagina(new PaginaInformativa(
                "FOOD",
                "Types of Food",
                1,
                "Food is such a big thing in all the world and it is different even when they seem to be the same."
                + " Some food is exclusive of ones country and some food is a mix of one, two, three or more cultures."
                + " But even if the food seems different we know they are name almost the same in their own categories."
                + " Meat, dairy, vegetables, fruits and grains are some types of food."
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "FOOD",
                "Costa Rican Food",
                2,
                "Our country has all kinds of dishes. We are know for our healthy food and our healthy life."
                + " Some places like Nicoya are know for having really really old people and science has prove that our healthy food helped."
                + " Like Mr. Jose Flores, he is 119 years old. Can you believe it."
                + " Gallo Pinto, Olla de Carne, Casado and Sopa Negra are some of our most popular everyday dishes."
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "FOOD",
                "Gallo Pinto",
                3,
                "Ingredients:"
                + "\n1. Rice"
                + "\n2. Beans"
                + "\n3. Onion"
                + "\n4. Sweet Pepper"
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "FOOD",
                "Olla de Carne",
                4,
                "Ingredients:"
                + "\n1. Beef meat    " + "    2. Sweet Corn    " + "    3. Garlic"
                + "\n4. Sweet Potato    " + "    5. Cabbage    " + "    6. Sweet Pepper"
                + "\n7. Potato    " + "    8. Squash    " + "    9. Celery"
                + "\n10. Carrot    " + "    11. Coriander"
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "FOOD",
                "Casado",
                5,
                "Ingredients:"
                + "\n1. Rice    " + "    2. Beans"
                + "\n3. Meat    " + "    4. Plantains"
                + "\n5. Lettuce    " + "    6. Tomato"
                + "\n7. Cucumber    " + "    8. Carrot"
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "FOOD",
                "Sopa Negra",
                6,
                "Ingredients:"
                + "\n1. Beans    " + "    2. Eggs"
                + "\n3. Onion    " + "    4. Sweet Pepper"
                + "\n5. Coriander    " + "    6. Garlic"
        ));

        modelo.agregarPagina(new PaginaActividad(
                "FOOD",
                "Practice",
                7,
                "Choose the correct ingredients for every Costa Rican dish."
        ));
    }
}
