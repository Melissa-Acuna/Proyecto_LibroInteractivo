/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Yirlani
 * Melissa Acuña C10057
 */
public class PaginaInformativa extends Pagina {

    public PaginaInformativa(String tema, String titulo, int numeroPagina, String contenido) {
        super(tema, titulo, numeroPagina, contenido);
    }

    @Override
    public String mostrarContenido() {
        return getContenido();
    }
}
