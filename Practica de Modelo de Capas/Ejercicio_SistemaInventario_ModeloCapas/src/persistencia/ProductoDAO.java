package persistencia;

import logica.*;

public class ProductoDAO {

    private final int CMAXIMA = 5;
    private int cantidadRegistrada = 0;
    private Producto productos[] = new Producto[CMAXIMA];

    public boolean registrarProducto(Producto producto) {
        if (cantidadRegistrada >= CMAXIMA) {
            return false;
        }

        productos[cantidadRegistrada] = producto;

        cantidadRegistrada++;
        return true;

    }
    //Metodo que busca el codigo del producto
    public Producto buscarProducto(int codigo) {
        for (int i = 0; i < cantidadRegistrada; i++) {
            //Si se encuentra el codigo, se le devuelve al usuario directamente la informacion completa que tiene esa posicion.
            if (productos[i].getCodigo() == codigo) {
                return productos[i];
            }
        }
        return null;
    }

    public Producto[] obtenerProducto() {
        Producto copia[] = new Producto[cantidadRegistrada];

        for (int i = 0; i < cantidadRegistrada; i++) {
            copia[i] = productos[i];
        }
        return copia;
    }

    public boolean hayEspacio()
    {
        return cantidadRegistrada < CMAXIMA;
    }
}
