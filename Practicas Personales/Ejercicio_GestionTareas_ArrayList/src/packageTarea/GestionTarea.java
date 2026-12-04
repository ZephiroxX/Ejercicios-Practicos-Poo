//Situación del problema
//Una pequeña empresa necesita un programa para administrar las tareas pendientes de sus empleados.
//
//Actualmente anotan las actividades en papel y tienen dificultades para saber cuáles están pendientes y cuáles ya fueron completadas.
//
//Tu trabajo consiste en desarrollar un programa que permita administrar dinámicamente una lista de tareas.
//Requisitos
//Crea una clase llamada GestionTareas.
//
//Debe utilizar:
//ArrayList<String> tareas = new ArrayList<>();
//
//
//Implementa las siguientes funcionalidades:
//1. Agregar una tarea nueva.
//2. Mostrar todas las tareas registradas.
//3. Consultar una tarea utilizando su posición.
//4. Modificar una tarea existente.
//5. Eliminar una tarea.
//6. Mostrar cuántas tareas existen.
//7. Comprobar si una tarea específica está registrada.
//8. Comprobar si la lista está vacía.
//
//Datos para probar
//Agrega inicialmente estas tareas:
//- Preparar informe financiero.
//- Revisar solicitudes de clientes.
//- Organizar reunión administrativa.
//- Actualizar inventario.
//- Enviar reporte mensual.
//Después realiza estas operaciones:
//Operación	Resultado esperado
//Agregar «Capacitar empleados»	6 tareas
//Modificar la tarea de índice 2	Debe cambiarse por «Reunión con proveedores»
//Eliminar la tarea de índice 3	Debe desaparecer «Actualizar inventario»
//Consultar índice 0	Preparar informe financiero
//Comprobar «Enviar reporte mensual»	Existe
//Consultar cantidad	5 tareas
//
//Restricciones:
//- No utilices arreglos tradicionales.
//- No utilices bases de datos.
//- No utilices interfaces gráficas.
//- Utiliza métodos para separar las operaciones.
//Objetivo de aprendizaje: comprender cómo una lista dinámica permite agregar, consultar, modificar y eliminar elementos sin tener que administrar manualmente el tamaño de un arreglo.
package packageTarea;

import java.util.ArrayList;

public class GestionTarea {

    private String tarea;
    private ArrayList<String> list = new ArrayList<>();

    public GestionTarea(String tarea) {
        this.tarea = tarea;
    }

    public void agregarTarea() {
        this.list.add(tarea);
    }

    public void mostrarTarea() {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
            System.out.println("");
        }
    }

    public void buscarTarea(int posicion) {
        list.get(posicion);
    }

    public void modificarTarea(String tarea, int posicion) {
        list.set(posicion, tarea);
    }

    public void eliminarTarea() {
        list.remove(tarea);
    }

    public void mostrarTareasExistentes() {
        list.size();
    }

    public void validarTarea(int posicion) {
        for (int i = 0; i < list.size(); i++) {
            if (i == posicion) {
                System.out.println("La tarea: " + list.get(posicion) + " esta registrada.");
                break;
            } else {
                System.out.println("La tarea no esta registrada.");
            }
        }
    }

    public void validarExistenciaDeTareas(ArrayList list) {
        if(list == null)
        {
            System.out.println("La lista esta vacia");
        }
        else
        {
            System.out.println("La lista contiene elementos");
        }
    }

}
