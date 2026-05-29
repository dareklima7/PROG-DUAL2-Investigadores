package net.salesianos.investigadores;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Clase Quimico: trabaja con una lista de elementos.
 */
public class Quimico extends Investigador implements TrabajoDual {

    private ArrayList<String> elementos;

    public Quimico(String nombre, double sueldo) {
        super(nombre, "Químico", sueldo);
        elementos = new ArrayList<>();
    }

    public void añadirElemento(String e) {
        elementos.add(e);
    }

    @Override
    public String estadoSueldo() {
        if (sueldo < 1200) {
            return "Sueldo insuficiente. Solicitar aumento.";
        }
        return "Sueldo correcto.";
    }

    @Override
    public void trabajar() {
        // Invertir lista
        Collections.reverse(elementos);
    }

    @Override
    public void trabajoDual() {
        // Hace el trabajo del biólogo → ordenar por longitud y eliminar mayor
        elementos.sort((a, b) -> a.length() - b.length());
        if (!elementos.isEmpty()) {
            elementos.remove(elementos.size() - 1);
        }
    }

    public void mostrarLista() {
        System.out.println("Elementos: " + elementos);
    }
}
