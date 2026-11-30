/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import modelo.Libro;
import modelo.Pagina;
import vista.GUI_ActividadColores;
import vista.GUI_Menu;
import vista.GUI_Resultados;
import modelo.PaginaInformativa;
import modelo.PaginaActividad;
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

    // Vistas
    private GUI_Menu vista;
    private GUI_Portada portada;
    private GUI_InfoLibro vistaLibro;
    private GUI_ActividadColores vistaActividad;
    private GUI_Resultados vistaResultados;

    public ControladorSistema() {

        modelo = new Libro();
        vista = new GUI_Menu();
        portada = new GUI_Portada();
        vistaLibro = new GUI_InfoLibro();

        vistaActividad = new GUI_ActividadColores();
        vistaResultados = new GUI_Resultados();

        indiceTemas = new ArrayList<>();
        posicion = 0;
        temaActual = "";

        prepararLibro();

        vista.addMenuListener(this);
        portada.addButtonListener(this);
        vistaLibro.addButtonListener(this);

        controladorColores = new ControladorColores(
                modelo,
                vista,
                vistaActividad,
                vistaResultados,
                vistaLibro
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
                JOptionPane.showMessageDialog(
                        vista,
                        "The food chapter is not available yet."
                );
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

            if (temaActual.equals("COLORS")) {
                controladorColores.iniciarActividad();

            } else if (temaActual.equals("FAMILY")) {

                JOptionPane.showMessageDialog(
                        vistaLibro,
                        "The family activity is not connected yet."
                );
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
                "The Primary Colors are Red, Blue and Yellow. They cannot be made with any other color."
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "COLORS",
                "Secondary Colors",
                2,
                "Mixing two primary colors makes secondary colors: Red + Yellow = Orange, Blue + Yellow = Green, Blue + Red = Purple."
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
                "Mother, father, brother, and sister are members of the immediate family."
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "FAMILY",
                "Extended Family",
                2,
                "Grandmother, grandfather, aunt, uncle, and cousin are part of the extended family."
        ));

        modelo.agregarPagina(new PaginaActividad(
                "FAMILY",
                "Practice",
                3,
                "Practice identifying family members and their relationships."
        ));
    }
}
