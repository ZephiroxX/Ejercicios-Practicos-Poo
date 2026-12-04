package recepcionPackage;

import javax.swing.JFrame;

public class VentanaRecepcion extends JFrame {

    public VentanaRecepcion() {
        setTitle("Sistema de Recepcion Medica");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        PanelRecepcion p1 = new PanelRecepcion();
        this.getContentPane().add(p1);
    }

}
