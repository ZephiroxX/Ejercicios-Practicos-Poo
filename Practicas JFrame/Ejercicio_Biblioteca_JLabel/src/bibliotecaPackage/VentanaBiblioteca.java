//
//Ejercicio 1 — Panel de control de una biblioteca ⭐⭐
//Situación:
//
//Una biblioteca universitaria necesita una pequeña interfaz gráfica que muestre información sobre sus servicios y el estado de sus instalaciones.
//
//Tu trabajo consiste en construir la interfaz utilizando JFrame, JPanel y JLabel.
//
//1. Clase VentanaBiblioteca
//- Debe heredar de JFrame.
//- Título: Sistema de Gestión Bibliotecaria.
//- Ancho: 650 píxeles.
//- Alto: 450 píxeles.
//- Posición centrada.
//- Cierre con EXIT_ON_CLOSE.
//
//2. Clase PanelBiblioteca
//- Debe heredar de JPanel.
//- Color de fondo: Color.WHITE.
//
//
//3. Etiquetas que debes crear
//Debes crear cinco etiquetas:
//Etiqueta	Texto
//1	BIBLIOTECA CENTRAL
//2	Información de servicios
//3	Préstamo de libros: Disponible
//4	Sala de lectura: Abierta
//5	Horario: 8:00 AM - 6:00 PM
//
//
//4. Modificación de colores
//Aplica las siguientes indicaciones:
//- La primera etiqueta debe tener letras blancas y fondo azul.
//- La segunda debe tener letras negras y fondo amarillo.
//- La tercera debe tener letras verdes y fondo blanco.
//- La cuarta debe tener letras blancas y fondo verde.
//- La quinta debe tener letras negras y fondo gris claro.
//
//Recuerda que el fondo de los JLabel debe ser opaco para que se visualice correctamente.
//
//
//5. Ubicación del texto
//Aquí aplicarás lo aprendido en el video 92:
//- Primera etiqueta: texto centrado horizontal y verticalmente.
//- Segunda etiqueta: texto alineado a la izquierda.
//- Tercera etiqueta: texto alineado a la derecha.
//- Cuarta etiqueta: texto centrado.
//- Quinta etiqueta: texto centrado.
//
//
//
//No necesitas utilizar coordenadas específicas para todas las etiquetas. Lo importante es practicar la alineación del texto dentro de cada componente.


package bibliotecaPackage;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class VentanaBiblioteca extends JFrame {

    public VentanaBiblioteca() {

        setTitle("Sistema de Gestión Bibliotecaria");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        PanelBiblioteca pBiblioteca = new PanelBiblioteca();
        this.getContentPane().add(pBiblioteca);

        pBiblioteca.setLayout(null);
        JLabel bCentral = new JLabel("BIBLIOTECA CENTRAL", SwingConstants.CENTER);
        JLabel infoServicios = new JLabel("Información de servicios", SwingConstants.LEFT);
        JLabel presLibros = new JLabel("Prestamo de libros: Disponible", SwingConstants.RIGHT);
        JLabel salaLectura = new JLabel("Sala de lectura: Abierta", SwingConstants.CENTER);
        JLabel horario = new JLabel("Horario: 8:00 AM - 6:00 PM", SwingConstants.CENTER);

        bCentral.setBounds(100, 25, 400, 40);
        infoServicios.setBounds(100, 50, 400, 40);
        presLibros.setBounds(100, 75, 400, 40);
        salaLectura.setBounds(100, 100, 400, 40);
        horario.setBounds(100, 200, 350, 35);

        bCentral.setOpaque(true);
        bCentral.setForeground(Color.WHITE);
        bCentral.setBackground(Color.BLUE);

        infoServicios.setOpaque(true);
        infoServicios.setForeground(Color.BLACK);
        infoServicios.setBackground(Color.YELLOW);

        presLibros.setOpaque(true);
        presLibros.setForeground(Color.GREEN);
        presLibros.setBackground(Color.WHITE);

        salaLectura.setOpaque(true);
        salaLectura.setForeground(Color.WHITE);
        salaLectura.setBackground(Color.GREEN);

        horario.setOpaque(true);
        horario.setForeground(Color.BLACK);
        horario.setBackground(Color.LIGHT_GRAY);

        pBiblioteca.add(bCentral);
        pBiblioteca.add(infoServicios);
        pBiblioteca.add(presLibros);
        pBiblioteca.add(salaLectura);
        pBiblioteca.add(horario);

    }
}
