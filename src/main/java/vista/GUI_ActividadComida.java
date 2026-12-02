/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JButton;

/**
 *
 * @author Yirlani
 */
public class GUI_ActividadComida extends javax.swing.JFrame {

    /**
     * Creates new form GUI_ActividadComida
     */
    public GUI_ActividadComida() {
        initComponents();
    }

    public void addButtonListener(ActionListener listener) {

        //botones de navegacion
        btnVolverMenu.setActionCommand("VOLVER AL MENU");
        btnRegresar.setActionCommand("REGRESAR_ACTIVIDAD");
        btnSiguiente.setActionCommand("RESULTADOS");
        btnPreguntaAnterior.setActionCommand("PREGUNTA ANTERIOR");
        btnPreguntaSiguiente.setActionCommand("SIGUIENTE PREGUNTA");
        btnOpcion1.setActionCommand("RESPUESTA");
        btnOpcion2.setActionCommand("RESPUESTA");
        btnOpcion3.setActionCommand("RESPUESTA");
        btnOpcion4.setActionCommand("RESPUESTA");
        btnOpcion5.setActionCommand("RESPUESTA");

        btnVolverMenu.addActionListener(listener);
        btnRegresar.addActionListener(listener);
        btnSiguiente.addActionListener(listener);
        btnPreguntaAnterior.addActionListener(listener);
        btnPreguntaSiguiente.addActionListener(listener);
        btnOpcion1.addActionListener(listener);
        btnOpcion2.addActionListener(listener);
        btnOpcion3.addActionListener(listener);
        btnOpcion4.addActionListener(listener);
        btnOpcion5.addActionListener(listener);
    }

    private JButton[] getBotonesOpciones() {
        return new JButton[]{btnOpcion1, btnOpcion2, btnOpcion3, btnOpcion4, btnOpcion5};
    }

    // bloqueada: no se puede responder (ya contestada o se acabó el tiempo)
    // elegidas: ingredientes ya escogidos en esta pregunta (quedan deshabilitados)
    public void mostrarPreg(int indice, int totalPreg, String pregunta, String imagen, String[] opciones,
            boolean bloqueada, List<String> elegidas) {

        lblProgreso.setText("Question " + (indice + 1) + " of " + totalPreg);
        lblPregunta.setText(pregunta);
        mostrarImagen(imagen);

        JButton[] botones = getBotonesOpciones();

        for (int i = 0; i < botones.length; i++) {

            if (opciones != null && i < opciones.length) {
                botones[i].setText(opciones[i]);
                botones[i].setVisible(true);

                boolean elegido = elegidas != null && elegidas.contains(opciones[i]);
                botones[i].setEnabled(!bloqueada && !elegido);

            } else {
                botones[i].setVisible(false);
            }
        }

        btnPreguntaAnterior.setEnabled(indice > 0);
        btnPreguntaSiguiente.setEnabled(indice < totalPreg - 1);
    }

    private void mostrarImagen(String imagen) {

        if (imagen != null && !imagen.isEmpty()) {

            java.net.URL icono = getClass().getResource(imagen);

            if (icono != null) {

                javax.swing.ImageIcon imagenOriginal
                        = new javax.swing.ImageIcon(icono);

                // Espacio disponible para la imagen
                int anchoDisponible = lblImagen.getWidth();
                int altoDisponible = lblImagen.getHeight();

                // Dimensiones originales
                int anchoOriginal = imagenOriginal.getIconWidth();
                int altoOriginal = imagenOriginal.getIconHeight();

                // Calcula la escala sin deformar la imagen
                double escala = Math.min(
                        (double) anchoDisponible / anchoOriginal,
                        (double) altoDisponible / altoOriginal
                );

                int nuevoAncho = (int) (anchoOriginal * escala);
                int nuevoAlto = (int) (altoOriginal * escala);

                // Redimensiona la imagen
                java.awt.Image imagenEscalada
                        = imagenOriginal.getImage().getScaledInstance(
                                nuevoAncho,
                                nuevoAlto,
                                java.awt.Image.SCALE_SMOOTH
                        );

                lblImagen.setIcon(new javax.swing.ImageIcon(imagenEscalada));

                lblImagen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                lblImagen.setVerticalAlignment(javax.swing.SwingConstants.CENTER);

            } else {
                lblImagen.setIcon(null);
            }

        } else {
            lblImagen.setIcon(null);
        }
    }

    public void bloquearOps() {
        for (JButton boton : getBotonesOpciones()) {
            boton.setEnabled(false);
        }
    }

    public void habilitarResultados(boolean estado) {
        btnSiguiente.setEnabled(estado);
    }

    public void actualizarTiempo(String txtTiempo) {
        if (lblTimer != null) {
            lblTimer.setText("Time: " + txtTiempo);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBack = new javax.swing.JPanel();
        btnRegresar = new javax.swing.JButton();
        btnSiguiente = new javax.swing.JButton();
        btnVolverMenu = new javax.swing.JButton();
        lblProgreso = new javax.swing.JLabel();
        lblPregunta = new javax.swing.JLabel();
        lblImagen = new javax.swing.JLabel();
        btnOpcion1 = new javax.swing.JButton();
        btnOpcion2 = new javax.swing.JButton();
        btnOpcion3 = new javax.swing.JButton();
        btnOpcion4 = new javax.swing.JButton();
        btnOpcion5 = new javax.swing.JButton();
        btnPreguntaSiguiente = new javax.swing.JButton();
        btnPreguntaAnterior = new javax.swing.JButton();
        lblTimer = new javax.swing.JLabel();
        lblBackground = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlBack.setBackground(new java.awt.Color(204, 255, 255));
        pnlBack.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/btnBack.png"))); // NOI18N
        btnRegresar.setBorderPainted(false);
        btnRegresar.setContentAreaFilled(false);
        pnlBack.add(btnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, -1, -1));

        btnSiguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/btnNext.png"))); // NOI18N
        btnSiguiente.setBorderPainted(false);
        btnSiguiente.setContentAreaFilled(false);
        pnlBack.add(btnSiguiente, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 460, -1, -1));

        btnVolverMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/btnBackMenu.png"))); // NOI18N
        btnVolverMenu.setBorderPainted(false);
        btnVolverMenu.setContentAreaFilled(false);
        pnlBack.add(btnVolverMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 450, -1, -1));

        lblProgreso.setFont(new java.awt.Font("Flavors", 0, 18)); // NOI18N
        lblProgreso.setForeground(new java.awt.Color(51, 0, 0));
        lblProgreso.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblProgreso.setText("Progreso");
        pnlBack.add(lblProgreso, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 60, 200, -1));

        lblPregunta.setFont(new java.awt.Font("Freckle Face", 0, 12)); // NOI18N
        lblPregunta.setForeground(new java.awt.Color(153, 51, 0));
        lblPregunta.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPregunta.setText("Pregunta");
        pnlBack.add(lblPregunta, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 467, -1));
        pnlBack.add(lblImagen, new org.netbeans.lib.awtextra.AbsoluteConstraints(169, 175, 170, 150));

        btnOpcion1.setText("opcion1");
        pnlBack.add(btnOpcion1, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 335, 120, -1));

        btnOpcion2.setText("opcion2");
        pnlBack.add(btnOpcion2, new org.netbeans.lib.awtextra.AbsoluteConstraints(195, 335, 120, -1));

        btnOpcion3.setText("opcion3");
        pnlBack.add(btnOpcion3, new org.netbeans.lib.awtextra.AbsoluteConstraints(345, 335, 120, -1));

        btnOpcion4.setText("opcion4");
        pnlBack.add(btnOpcion4, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 368, 120, -1));

        btnOpcion5.setText("opcion5");
        pnlBack.add(btnOpcion5, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 368, 120, -1));

        btnPreguntaSiguiente.setText("->");
        pnlBack.add(btnPreguntaSiguiente, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 405, -1, -1));

        btnPreguntaAnterior.setText("<-");
        pnlBack.add(btnPreguntaAnterior, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 405, -1, -1));

        lblTimer.setForeground(new java.awt.Color(153, 51, 0));
        lblTimer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTimer.setText("Timer");
        pnlBack.add(lblTimer, new org.netbeans.lib.awtextra.AbsoluteConstraints(168, 100, 190, -1));

        lblBackground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/background2.png"))); // NOI18N
        pnlBack.add(lblBackground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBack, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnOpcion1;
    private javax.swing.JButton btnOpcion2;
    private javax.swing.JButton btnOpcion3;
    private javax.swing.JButton btnOpcion4;
    private javax.swing.JButton btnOpcion5;
    private javax.swing.JButton btnPreguntaAnterior;
    private javax.swing.JButton btnPreguntaSiguiente;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JButton btnVolverMenu;
    private javax.swing.JLabel lblBackground;
    private javax.swing.JLabel lblImagen;
    private javax.swing.JLabel lblPregunta;
    private javax.swing.JLabel lblProgreso;
    private javax.swing.JLabel lblTimer;
    private javax.swing.JPanel pnlBack;
    // End of variables declaration//GEN-END:variables
}
