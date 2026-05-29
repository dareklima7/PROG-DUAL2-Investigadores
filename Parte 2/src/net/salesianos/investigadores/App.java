package net.salesianos.investigadores;

import java.util.InputMismatchException;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Selecciona tipo de investigador:");
            System.out.println("1. Matemático");
            System.out.println("2. Biólogo");
            System.out.println("3. Químico");

            int opcion = sc.nextInt();
            sc.nextLine();

            Investigador inv = null;

            switch (opcion) {
                case 1:
                    inv = new Matematico("Carlos", 1700);
                    break;
                case 2:
                    inv = new Biologo("Ana", 1400);
                    break;
                case 3:
                    inv = new Quimico("Luis", 1100);
                    break;
                default:
                    System.out.println("Opción no válida.");
                    return;
            }

            System.out.println("\n--- IDENTIFICACIÓN ---");
            System.out.println(inv.identificacion());
            System.out.println(inv.estadoSueldo());

            System.out.println("\n--- TRABAJAR ---");
            inv.trabajar();

            if (inv instanceof Matematico m) {
                m.trabajar(2);
                m.mostrarMatriz();
            }

            if (inv instanceof Biologo b) {
                b.añadirEspecimen("ratón");
                b.añadirEspecimen("mosquito");
                b.añadirEspecimen("elefante");
                b.trabajar();
                b.mostrarLista();
                b.trabajoDual();
                b.mostrarLista();
            }

            if (inv instanceof Quimico q) {
                q.añadirElemento("H2O");
                q.añadirElemento("C6H12O6");
                q.añadirElemento("NaCl");
                q.trabajar();
                q.mostrarLista();
                q.trabajoDual();
                q.mostrarLista();
            }

        } catch (InputMismatchException e) {
            System.out.println("ERROR: Debes introducir un número entero.");
        } finally {
            System.out.println("\nPrograma finalizado correctamente.");
            sc.close();
        }
    }
}
