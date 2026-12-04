package logica;

import persistencia.ProductoDAO;

public class GestionInventario {

    private ProductoDAO productoDAO = new ProductoDAO();

    public String registrarProducto(Producto producto) {
        if (producto.getCodigo() < 0) {
            return "Error: El codigo debe ser positivo";
        }

        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
           return  "Error: El nombre no puede estar vacio";
        }

        if (producto.getPrecio() < 0) {
            return "Error: El precio no puede ser negativo";
        }

        if (producto.getCantidad() < 0) {
            return "La cantidad no puede ser negativa";
        }

        if (!productoDAO.hayEspacio()) {
            return "El inventario esta lleno";
        }

        if (productoDAO.buscarProducto(producto.getCodigo()) != null) {
            return "Ya existe un producto con ese codigo";
        }

        productoDAO.registrarProducto(producto);

        return "Producto registrado correctamente";
    }


    
    
    
    public Producto buscarProducto(int codigo) {

        return productoDAO.buscarProducto(codigo);
    }

    public Producto[] obtenerProductos() {
        return productoDAO.obtenerProducto();
    }

    public double calcularValorInventario() {
        double total = 0;
        Producto productos[] = productoDAO.obtenerProducto();

        for (int i = 0; i < productos.length; i++) {
            total += productos[i].valorTotal();
        }

        return total;
    }
    
    
    
    
}
