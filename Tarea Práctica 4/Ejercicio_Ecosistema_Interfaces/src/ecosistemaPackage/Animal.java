package ecosistemaPackage;

public class Animal extends Organismo implements Movible, ConsumidorEnergia {

    private double velocidad;
    private int distanciaRecorrida;
    private double energiaConsumida;

    public Animal(String nombre, double energia, int edad, double velocidad) {
        super(nombre, energia, edad);
        this.velocidad = velocidad;
    }

    @Override
    public String realizarActividad() {
        return "\nEl animal caza para sobrevivir";
    }

    @Override
    public void mover(int distancia) {
        if (distancia < 0) {
            System.out.println("Distancia no valida");
        } else {
            distanciaRecorrida += distancia;
        }

    }

    @Override
    public double obtenerDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    @Override
    public void consumirEnergia(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad no valida");
        } else {
            if (getEnergia() >= cantidad) {
                setEnergia(getEnergia() - cantidad);
                energiaConsumida += cantidad;
            }
        }
    }

    @Override
    public double obtenerEnergiaConsumida() {
        return energiaConsumida;
    }

    @Override
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.println("Velocidad: " + velocidad);
        System.out.println("Distancia Recorrida: " + distanciaRecorrida);
        System.out.println("Energia Consumida: " + energiaConsumida);
    }
}
