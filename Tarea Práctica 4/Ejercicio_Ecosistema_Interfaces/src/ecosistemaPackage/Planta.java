package ecosistemaPackage;

public class Planta extends Organismo implements ProductorEnergia {

    private String tipoLuz;

    private double energiaProducida;

    public Planta(String nombre, double energia, int edad, String tipoLuz) {
        super(nombre, energia, edad);
        this.tipoLuz = tipoLuz;
    }

    @Override
    public String realizarActividad() {
        return "\nLa planta crece al recibir luz, abono y agua que le llega de las montanias";
    }

    //Segun la cantidad de abono que reciba
    @Override
    public void producirEnergia(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("Cantidad invalida");
        } else {
            if (cantidad <= 35 && tipoLuz.equals("ultra violeta")) {  //Si el abono es menor o igual a 100.
                setEnergia(getEnergia() + 8.5);
                energiaProducida += 8.5;
            } else if ((cantidad > 35  && cantidad <= 75) & tipoLuz.equals("roja")) { // o si el abano es igual o moner a 50.
                setEnergia(getEnergia() + 12.5);
                energiaProducida += 12.5;
            } else  if(cantidad > 75 ){
                setEnergia(getEnergia() + 25.0);
                energiaProducida += 25.0;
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
        System.out.println("Tipo de luz: " + tipoLuz);
        System.out.println("Energia producida: " + obtenerEnergiaProducida());
    }

}
