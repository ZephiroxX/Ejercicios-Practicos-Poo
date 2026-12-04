package logica;

public class Producto {

    private int codigo;
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(int codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;

    }

    public boolean necesitaReposicion() {

        return cantidad <= 5;
    }

    public double valorTotal() {
        return precio * cantidad;
    }

    @Override
    public String toString() {
        return "\nCodigo: " + codigo
                + "\nNombre: " + nombre
                + "\nPrecio: " + precio
                + "\nCantidad: " + cantidad
                + "\nValor Total: " + valorTotal();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

}
