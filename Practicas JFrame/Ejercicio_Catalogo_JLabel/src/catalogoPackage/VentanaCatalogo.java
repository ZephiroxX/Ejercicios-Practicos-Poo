package catalogoPackage;

import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class VentanaCatalogo extends JFrame {

    public VentanaCatalogo() {
        setTitle("Tienda R&S");
        setSize(650, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        PanelCatalogo pCatalogo = new PanelCatalogo();
        pCatalogo.setLayout(null);
        this.getContentPane().add(pCatalogo);

        JLabel catalogo = new JLabel("CATÁLOGO DE TECNOLOGÍA");

        catalogo.setOpaque(true);
        catalogo.setFont(new Font("century", 3, 20));
        catalogo.setForeground(Color.WHITE);
        catalogo.setBounds(25, 15, 600, 65);

        JLabel laptop = new JLabel(new ImageIcon("laptop.jpg"));
        laptop.setBounds(175, 65, 300, 90);

        JLabel computadoraEscritorio = new JLabel(new ImageIcon("computadora.jpg"));
        computadoraEscritorio.setBounds(175, 190, 300, 90);
        JLabel tablet = new JLabel(new ImageIcon("tablet.jpg"));
        tablet.setBounds(175, 315, 300, 65);

        JLabel laptopText = new JLabel("Laptop");
        JLabel computadoraText = new JLabel("Computadora");
        JLabel tabletText = new JLabel("tablet");

        laptopText.setOpaque(true);
        laptopText.setFont(new Font("book antiqua", 2, 10));
        laptopText.setBounds(175, 155, 300, 25);
        laptopText.setForeground(Color.WHITE);

        computadoraText.setOpaque(true);
        computadoraText.setFont(new Font("book antiqua", 2, 10));
        computadoraText.setBounds(175, 280, 300, 25);
        computadoraText.setForeground(Color.WHITE);

        tabletText.setOpaque(true);
        tabletText.setFont(new Font("book antiqua", 2, 10));
        tabletText.setBounds(175, 380, 300, 25);
        tabletText.setForeground(Color.WHITE);

        pCatalogo.add(laptop);
        pCatalogo.add(computadoraEscritorio);
        pCatalogo.add(tablet);
        pCatalogo.add(laptopText);
        pCatalogo.add(computadoraText);
        pCatalogo.add(tabletText);
        pCatalogo.add(catalogo);

    }

}
