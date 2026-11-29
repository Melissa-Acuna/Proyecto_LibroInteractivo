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
import vista.GUI_ColoresPrimarios;
import vista.GUI_ColoresSecundarios;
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

    private Libro modelo;
    private ControladorColores controladorColores;

    // Vista
    private GUI_Menu vista;
    private GUI_Portada portada;
    private GUI_InfoLibro vistaLibro;

    public ControladorSistema() {

        modelo = new Libro();
        vista = new GUI_Menu();
        portada = new GUI_Portada();
        vistaLibro = new GUI_InfoLibro();
        indiceTemas = new ArrayList<>();
        posicion = 0;

        prepararLibro();

        vista.addMenuListener(this);
        portada.addButtonListener(this);
        vistaLibro.addButtonListener(this);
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
                abrirColores();
                break;

            case "FAMILIA":
                abrirTema("FAMILY");
                break;

            case "COMIDA":

                break;

            case "SIGUIENTE":
                avanzar();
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

    private void abrirTema(String tema) {
        indiceTemas.clear();
        int indice = modelo.buscarIndicePaginaPorTema(tema, 0);

        while (indice != -1) {
            indiceTemas.add(indice);
            indice = modelo.buscarIndicePaginaPorTema(tema, indice + 1);
        }

        if (indiceTemas.isEmpty()) {
            JOptionPane.showMessageDialog(
                    vista,
                    "No hay páginas registradas para el tema "
            );
            return;
        }

        posicion = 0;
        vista.setVisible(false);
        vistaLibro.setLocationRelativeTo(null);
        vistaLibro.setVisible(true);
        mostrarPaginaActual();
    }

    private void avanzar() {
        if (posicion < indiceTemas.size() - 1) {
            posicion++;
            mostrarPaginaActual();
        }
    }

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

    private void mostrarPaginaActual() {
        int indiceReal = indiceTemas.get(posicion);
        Pagina pagina = modelo.obtenerPagina(indiceReal);

        if (pagina != null) {
            vistaLibro.mostrarPaginas(pagina.getTitulo(), pagina.mostrarContenido(), "");
            boolean haySiguiente = posicion < indiceTemas.size() - 1;
            vistaLibro.habilitarSiguiente(haySiguiente);
        }
    }

    public void abrirColores() {
        GUI_ColoresPrimarios vistaPrimarios = new GUI_ColoresPrimarios();
        GUI_ColoresSecundarios vistaSecundarios = new GUI_ColoresSecundarios();
        GUI_ActividadColores vistaActividad = new GUI_ActividadColores();
        GUI_Resultados vistaResultados = new GUI_Resultados();

        controladorColores = new ControladorColores(modelo, vista, vistaPrimarios, vistaSecundarios, vistaActividad, vistaResultados);

        vista.setVisible(false);

        controladorColores.iniciar();
    }

    private void prepararLibro() {

        //colores
        modelo.agregarPagina(new PaginaInformativa(
                "COLORS",
                "Primary Colors",
                1,
                "The Primary Colors are Red, Blue and Yellow. They cannot be made with any other color."
        ));

        modelo.agregarPagina(new PaginaInformativa(
                "COLORS",
                "Secundary Colors",
                2,
                "Mixing two primary colors makes secondary colors: Red + Yellow = Orange, Blue + Yellow = Green, Blue + Red = Purple."
        ));

        modelo.agregarPagina(new PaginaActividad(
                "COLORS",
                "Practice",
                3,
                "Identify which primary colors form each secondary color."
        ));

        //Familia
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
