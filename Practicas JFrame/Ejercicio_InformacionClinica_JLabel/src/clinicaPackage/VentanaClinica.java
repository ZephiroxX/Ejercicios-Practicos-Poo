//Ejercicio 1 — Sistema de información de una clínica ⭐
//Situación: Una clínica necesita una ventana que muestre información general de sus servicios mediante etiquetas.
//
//Requisitos:
//
//1. Crear VentanaClinica, que herede de JFrame.
//2. Crear PanelClinica, que herede de JPanel.
//3. Crear cuatro etiquetas (JLabel) con estos textos:
//   - CLÍNICA CENTRAL
//   - Servicios médicos
//   - Consulta general
//   - Horario: 8:00 AM - 5:00 PM
//4. Agregar las cuatro etiquetas al panel.
//5. Agregar el panel a la ventana.
//6. Configurar el título, tamaño, posición inicial y cierre de la ventana.
//7. Crear una clase Main para ejecutar el programa.
//
//Resultado esperado: al ejecutar el programa, debe aparecer una ventana con las cuatro etiquetas visibles y organizadas en el panel.
//
//

package clinicaPackage;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class VentanaClinica extends JFrame {

    public VentanaClinica() {
        PanelClinica pClinica = new PanelClinica();
        JLabel clinica = new JLabel("CLÍNICA CENTRAL");
        JLabel servMedicos = new JLabel("Servicios médicos");
        JLabel consGeneral = new JLabel("Consulta general");
        JLabel horario = new JLabel("8:00 AM - 5:00 PM");

        setTitle("Clinica Jimenez");
        setSize(640, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.getContentPane().add(pClinica);
        pClinica.setLayout(null);

        pClinica.add(clinica);
        pClinica.add(servMedicos);
        pClinica.add(consGeneral);
        pClinica.add(horario);

        clinica.setBounds(120, 40, 400, 40);
        servMedicos.setBounds(100, 100, 300, 35);
        consGeneral.setBounds(100, 155, 300, 35);
        horario.setBounds(75, 210, 350, 35);

    }

}
