package ecosistemaPackage;

public abstract class Organismo {

    private String nombre;
    private double energia;
    private int edad;

    public Organismo(String nombre, double energia, int edad) {
        this.nombre = nombre;
        if (energia < 0 || edad < 0) {
            throw new IllegalArgumentException("Error: Datos no validos");
        } else {
            this.energia = energia;
            this.edad = edad;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public double getEnergia() {
        return energia;
    }

    public int getEdad() {
        return edad;
    }

    public void setEnergia(double energia) {
        this.energia = energia;
    }

    public abstract String realizarActividad();

    public void mostrarEstado() {
        System.out.println("\nNombre: " + nombre + "\nEnergia: " + energia + "\nEdad: " + edad);
    }

}
