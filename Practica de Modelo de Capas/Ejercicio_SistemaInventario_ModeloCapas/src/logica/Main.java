package logica;

import igu.VentanaInventario;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        GestionInventario inventario = new GestionInventario();
//
//        Producto p1 = new Producto(2343, "Leche", 100.0, 2);
//        Producto p2 = new Producto(3564, "Queso", 60.0, 3);
//        Producto p3 = new Producto(546, "Arroz", 310, 2);
//
//        System.out.println(inventario.registrarProducto(p1));
//        System.out.println(inventario.registrarProducto(p2));
//        System.out.println(inventario.registrarProducto(p3));
//
//        System.out.println("\nProductos Registrados");
//
//        Producto productos[] = inventario.obtenerProductos();
//
//        for (int i = 0; i < productos.length; i++) {
//            System.out.println("\n"+ productos[i]);  
//
//            if (productos[i].necesitaReposicion()) {
//                System.out.println("\nEl producto necesita reposicion");
//            } else {
//                System.out.println("\nEl producto no necesita reposicion");
//            }
//
//        }
//
//        System.out.println("\nValor Total del Inventario: " + inventario.calcularValorInventario());
//        
//        System.out.println("");
//        
//        System.out.println("\nDigite el codigo del producto a buscar");
//        int bCodigo = input.nextInt();
//
//        
//        
//        System.out.println("\nResultado de busqueda");
//        Producto encontrado = inventario.buscarProducto(bCodigo);
//
//        if (encontrado != null) {
//            System.out.println(encontrado);
//        } else {
//            System.out.println("\nEl producto solicitado no fue encontrado");
//        }
//        
//        input.close();

        VentanaInventario v1 = new VentanaInventario();
        
        v1.setVisible(true);
    }

}
