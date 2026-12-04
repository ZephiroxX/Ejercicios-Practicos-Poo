package ecosistemaPackage;

public class OrganismoArtificial extends Organismo implements Movible, ProductorEnergia {

    private double capacidadBateria;
    private int distanciaRecorrida;
    private double energiaProducida;

    public OrganismoArtificial(String nombre, double energia, int edad, double capacidadBateria) {
        super(nombre, energia, edad);
        if (capacidadBateria <= 0 || capacidadBateria >  getEnergia()) {
            throw new IllegalArgumentException("Capacidad Invalida");
        } else {
            this.capacidadBateria = capacidadBateria;
        }

    }

    @Override
    public String realizarActividad() {
        return "\nEl Organismo artificial consume materia para desplazarse";
    }

    @Override
    public void mover(int distancia) {
        if (distancia <= 0) {
            System.out.println("Error: Bateria o distancia no valida");
        } else {
            distanciaRecorrida += distancia;
        }

    }

    @Override
    public double obtenerDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    @Override
    public void producirEnergia(double cantidad) {  //Cantidad de materia
        if (cantidad <= 0) {
            System.out.println("Cantidad no valida");
        } else {
            if (cantidad <= 25 ) {
                setEnergia(getEnergia() + 15.0);
                energiaProducida += 15.0;
            } else if ((cantidad > 25 && cantidad <= 75) ) {
                setEnergia(getEnergia() + 20.0);
                energiaProducida += 20.0;
            } else if (cantidad > 75 ) {
                setEnergia(getEnergia() + 30.0);
                energiaProducida += 30.0;
            }
        }
    }

    @Override
    public double obtenerEnergiaProducida() {
        return energiaProducida;
    }

    @Override
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.println("Capacidad de la bateria: " + capacidadBateria);
        System.out.println("Distancia Recorrida: " + distanciaRecorrida);
        System.out.println("Energia Producida: " + energiaProducida);
    }
}
