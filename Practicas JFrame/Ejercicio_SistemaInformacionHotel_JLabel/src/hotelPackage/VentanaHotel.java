//Ejercicio 2 — Sistema de información de un hotel ⭐⭐
//Situación:
//
//Un hotel necesita una ventana que muestre información general de sus instalaciones y servicios. Tu tarea será desarrollar la interfaz utilizando etiquetas 
//(JLabel).
//
//Requisitos
//
//
//1. Clase VentanaHotel
//
//- Debe heredar de JFrame.
//- Título: Sistema de Información Hotelera.
//- Ancho: 650 píxeles.
//- Alto: 450 píxeles.
//- Posición centrada.
//- Cierre con EXIT_ON_CLOSE.
//
//
//2. Clase PanelHotel
//- Debe heredar de JPanel.
//- Su color de fondo será Color.WHITE.
//
//3. Etiquetas (JLabel)
//Debes crear cinco etiquetas con los siguientes textos:
//
//Etiqueta	Texto
//1	HOTEL PARAÍSO
//2	Información general
//3	Habitaciones disponibles: 25
//4	Restaurante: Disponible
//5	Horario de recepción: 24 horas
//
//4. Organización
//- Todas las etiquetas deben agregarse a PanelHotel.
//- El panel debe agregarse a VentanaHotel.
//- Las etiquetas deben aparecer una debajo de otra.
//- El texto debe ser completamente visible.
//
//
//5. Clase Main
//
//Debe crear un objeto de VentanaHotel y mostrarlo.
package hotelPackage;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class VentanaHotel extends JFrame {

    public VentanaHotel() {
        setTitle("Sistema de Información Hotelera");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        PanelHotel pHotel = new PanelHotel();
        this.getContentPane().add(pHotel);
        //pHotel.setLayout(null);

        JLabel hParaiso = new JLabel("HOTEL PARAÍSO");
        JLabel iGeneral = new JLabel("Información general");
        JLabel hDisponibles = new JLabel("Habitaciones disponibles: 25");
        JLabel restaurante = new JLabel("Restaurante: Disponible");
        JLabel horario = new JLabel("Horario de recepción: 24 horas");

         
        pHotel.add(hParaiso);
        pHotel.add(iGeneral);
        pHotel.add(hDisponibles);
        pHotel.add(restaurante);
        pHotel.add(horario);

    }
}
