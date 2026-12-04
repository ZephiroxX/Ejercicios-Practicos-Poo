//Contexto: Una universidad necesita una ventana gráfica para mostrar información institucional a estudiantes y visitantes.
//
//Enunciado:
//
//Desarrolla una aplicación en Java Swing que presente un panel informativo de una universidad. 
//La interfaz debe contener cinco etiquetas (JLabel) con información institucional y utilizar diferentes fuentes,
// estilos y tamaños de texto para establecer una jerarquía visual.
//
//Requisitos:
//1. Crear una ventana JFrame llamada VentanaUniversidad.
//2. Crear un panel JPanel llamado PanelUniversidad.
//
//3. Agregar cinco etiquetas:
//   - UNIVERSIDAD TECNOLÓGICA CENTRAL
//   - Facultad de Ingeniería
//   - Departamento de Informática
//   - Carreras disponibles: 8
//   - Horario administrativo: 8:00 AM - 5:00 PM
//
//4. Utilizar setFont() para modificar el tipo de letra, estilo y tamaño de las etiquetas.
//5. Diferenciar visualmente el título principal de los demás textos.
//6. Mantener la estructura de clases utilizada en los ejercicios anteriores.
//
//Comportamiento esperado:
//
//Al ejecutar el programa, aparecerá una ventana con la información de la universidad. 
//El nombre de la institución deberá destacar visualmente por encima de los demás textos. 
//Las etiquetas secundarias deberán tener una apariencia diferente según su importancia.


package universidadPackage;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class VentanaUniversidad extends JFrame {

    public VentanaUniversidad() {
        setTitle("ITLA");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        PanelUniversidad pUniversidad = new PanelUniversidad();
        pUniversidad.setLayout(null);

        this.getContentPane().add(pUniversidad);

        JLabel uTecnologica = new JLabel(" UNIVERSIDAD TECNOLÓGICA CENTRAL", SwingConstants.CENTER);
        JLabel facultadIngenieria = new JLabel("Facultad de Ingeniería", SwingConstants.CENTER);
        JLabel departamentoInformatica = new JLabel("Departamento de Informática", SwingConstants.CENTER);
        JLabel carrerasDisponibles = new JLabel("Carreras disponibles: 8", SwingConstants.CENTER);
        JLabel horario = new JLabel("Horario administrativo: 8:00 AM - 5:00 PM", SwingConstants.CENTER);

        uTecnologica.setOpaque(true);
        uTecnologica.setForeground(Color.WHITE);
        uTecnologica.setBackground(Color.BLACK);
        uTecnologica.setBounds(25, 45, 600, 65);
        uTecnologica.setFont(new Font("dubai", 1, 25));

        facultadIngenieria.setOpaque(true);
        facultadIngenieria.setForeground(Color.WHITE);
        facultadIngenieria.setBackground(Color.BLACK);
        facultadIngenieria.setBounds(25, 125, 600, 40);
        facultadIngenieria.setFont(new Font("arial narrow", 2, 15));

        departamentoInformatica.setOpaque(true);
        departamentoInformatica.setForeground(Color.WHITE);
        departamentoInformatica.setBackground(Color.BLACK);
        departamentoInformatica.setBounds(25, 180, 600, 40);
        departamentoInformatica.setFont(new Font("arial narrow", 3, 15));

        carrerasDisponibles.setOpaque(true);
        carrerasDisponibles.setForeground(Color.WHITE);
        carrerasDisponibles.setBackground(Color.BLACK);
        carrerasDisponibles.setBounds(25, 235, 600, 40);
        carrerasDisponibles.setFont(new Font("book antiqua", 0, 15));

        horario.setOpaque(true);
        horario.setForeground(Color.WHITE);
        horario.setBackground(Color.BLACK);
        horario.setBounds(25, 290, 600, 40);
        horario.setFont(new Font("century", 2, 10));

        pUniversidad.add(uTecnologica);
        pUniversidad.add(facultadIngenieria);
        pUniversidad.add(departamentoInformatica);
        pUniversidad.add(carrerasDisponibles);
        pUniversidad.add(horario);
    }
}
