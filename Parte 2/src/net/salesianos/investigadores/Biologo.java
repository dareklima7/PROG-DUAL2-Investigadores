package net.salesianos.investigadores;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Clase Biologo: trabaja con una lista de especímenes.
 */
public class Biologo extends Investigador implements TrabajoDual {

    private ArrayList<String> especimenes;

    public Biologo(String nombre, double sueldo) {
        super(nombre, "Biólogo", sueldo);
        especimenes = new ArrayList<>();
    }

    public void añadirEspecimen(String e) {
        especimenes.add(e);
    }

    @Override
    public String estadoSueldo() {
        if (sueldo < 1500) {
            return "Sueldo insuficiente. Solicitar aumento.";
        }
        return "Sueldo correcto.";
    }

    @Override
    public void trabajar() {
        // Ordenar por longitud
        especimenes.sort((a, b) -> a.length() - b.length());

        // Eliminar el mayor
        if (!especimenes.isEmpty()) {
            especimenes.remove(especimenes.size() - 1);
        }
    }

    @Override
    public void trabajoDual() {
        // Hace el trabajo del químico → invertir lista
        Collections.reverse(especimenes);
    }

    public void mostrarLista() {
        System.out.println("Especímenes: " + especimenes);
    }
}
