import Data.DetectorBordes;
import Utils.PGMUtils;
import Utils.PNGUtils;
import Utils.UtilsGrey;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.JFileChooser;


public class Subirimagen extends javax.swing.JFrame {

    private String rutaImagen;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Subirimagen.class.getName());

    public Subirimagen() {
        initComponents();
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jFileChooser1 = new javax.swing.JFileChooser();
        jButton1 = new javax.swing.JButton();
        Jlabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        jButton1.setText("Subir");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        Jlabel1.setFont(new java.awt.Font("Segoe UI Emoji", 0, 22)); // NOI18N
        Jlabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Jlabel1.setText("procesador de Bordes Para Imagenes Satelitales");
        Jlabel1.setAlignmentX(2.0F);
        Jlabel1.setAlignmentY(5.0F);
        Jlabel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel2.setFont(new java.awt.Font("Segoe UI Historic", 0, 18)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Inserte su imagen aqui");

        jButton2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 14)); // NOI18N
        jButton2.setText("Procesar");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(Jlabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 755, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(145, 145, 145)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 508, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(346, 346, 346)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(Jlabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(56, 56, 56))
        );

        jButton1.getAccessibleContext().setAccessibleDescription("");
        jLabel2.getAccessibleContext().setAccessibleDescription("");

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents


    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
                                              
    JFileChooser selector = new JFileChooser();
    selector.setDialogTitle("Selecciona una imagen");

    // Filtros opcionales
    selector.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Imágenes JPG, PNG", "jpg", "jpeg", "png"
    ));

    int opcion = selector.showOpenDialog(this);

    if (opcion == JFileChooser.APPROVE_OPTION) {
        File archivoSeleccionado = selector.getSelectedFile();
        rutaImagen = archivoSeleccionado.getAbsolutePath();  // Guarda la ruta en memoria

        // Mostrar la ruta en un JLabel
        jLabel2.setText("Imagen cargada: " + archivoSeleccionado.getName());
       
        System.out.println("Imagen seleccionada: " + rutaImagen);
    }
 
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
                                         

    if (rutaImagen == null) {
        javax.swing.JOptionPane.showMessageDialog(this, 
            "Primero suba una imagen.", 
            "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        File archivo = new File(rutaImagen);
        BufferedImage img = javax.imageio.ImageIO.read(archivo);

        if (img == null) {
            throw new RuntimeException("No se pudo leer la imagen seleccionada.");
        }

        int[][] gris = UtilsGrey.convertirAGris(img);

        int tamVentana = 7;
        double umbral = 1.5;

        int[][] bordes = DetectorBordes.detectarBordesIntegral(gris, tamVentana, umbral);

        File carpetaSalida = new File("output");
        if (!carpetaSalida.exists()) {
            carpetaSalida.mkdirs();
        }

        String nombreBase = archivo.getName();
        int pos = nombreBase.lastIndexOf('.');
        if (pos != -1) {
            nombreBase = nombreBase.substring(0, pos);
        }

        String rutaPGM = "output/" + nombreBase + "_bordes.pgm";
        String rutaPNG = "output/" + nombreBase + "_bordes.png";

        PGMUtils.guardarPGM(bordes, rutaPGM);
        PNGUtils.guardarPNG(bordes, rutaPNG);


        javax.swing.JOptionPane.showMessageDialog(this,"Imagen procesada correctamente.\n"
                + "Guardado en:\n"
                + rutaPNG + "\n"
                + rutaPGM,
                "Éxito",
                javax.swing.JOptionPane.INFORMATION_MESSAGE
        );

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this,
                "Error al procesar: " + e.getMessage(),
                "Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }

    }//GEN-LAST:event_jButton2ActionPerformed


    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Subirimagen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Jlabel1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JFileChooser jFileChooser1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
