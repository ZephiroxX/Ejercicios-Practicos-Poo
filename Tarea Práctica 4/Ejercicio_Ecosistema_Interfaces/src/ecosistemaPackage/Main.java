package ecosistemaPackage;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Organismo organismos[] = new Organismo[6];
        Movible movibles[] = new Movible[4];
        ConsumidorEnergia consumidores[] = new ConsumidorEnergia[2];

        ProductorEnergia productores[] = new ProductorEnergia[4];

        Planta p1 = new Planta("Guanabana", 50.0, 3, "ultra violeta");
        Planta p2 = new Planta("Trxiona eletu", 80, 50, "roja");
        Animal a1 = new Animal("Perro", 100.0, 3, 50);
        Animal a2 = new Animal("Gato", 100.0, 1, 55);
        OrganismoArtificial ia1 = new OrganismoArtificial("Robot", 78.0, 5, 76.0);
        OrganismoArtificial ia2 = new OrganismoArtificial("Autonomo", 100.0, 2, 90.0);

        organismos[0] = p1;
        organismos[1] = p2;
        organismos[2] = a1;
        organismos[3] = a2;
        organismos[4] = ia1;
        organismos[5] = ia2;

        productores[0] = p1;
        productores[1] = p2;
        productores[2] = ia1;
        productores[3] = ia2;

        movibles[0] = a1;
        movibles[1] = a2;
        movibles[2] = ia1;
        movibles[3] = ia2;

        consumidores[0] = a1;
        consumidores[1] = a2;

        double cantidadMateriales;

        for (int k = 0; k < productores.length; k++) {
            System.out.println("\nDigite la cantidad de materiales para el productor " + (k + 1));
            System.out.print("Cantidad: ");
            cantidadMateriales = input.nextDouble();

            productores[k].producirEnergia(cantidadMateriales);

            System.out.println("\nEnergia producida: " + (k + 1));
            System.out.println(productores[k].obtenerEnergiaProducida());

        }

        for (int i = 0; i < organismos.length; i++) {
            System.out.println(organismos[i].realizarActividad());
            organismos[i].mostrarEstado();
            System.out.println("----------------------------");

        }

    }

}
