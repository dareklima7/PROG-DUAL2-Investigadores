package net.salesianos.investigadores;

/**
 * Clase abstracta base para todos los investigadores.
 * Contiene atributos y métodos comunes.
 */
public abstract class Investigador {

    protected String nombre;
    protected String especialidad;
    protected double sueldo;

    /**
     * Constructor base para todos los investigadores.
     */
    public Investigador(String nombre, String especialidad, double sueldo) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.sueldo = sueldo;
    }

    //GETTERS Y SETTERS 

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public double getSueldo() { return sueldo; }
    public void setSueldo(double sueldo) { this.sueldo = sueldo; }

    // MÉTODOS COMUNES

    /**
     * Muestra los datos del investigador.
     */
    public String identificacion() {
        return "Nombre: " + nombre +
               " | Especialidad: " + especialidad +
               " | Sueldo: " + sueldo;
    }

    /**
     * Suma dos valores enteros.
     */
    public int suma(int a, int b) {
        return a + b;
    }

    /**
     * Resta dos valores enteros.
     */
    public int resta(int a, int b) {
        return a - b;
    }

    //MÉTODOS ABSTRACTOS

    /**
     * Cada tipo de investigador define su propio estado del sueldo.
     */
    public abstract String estadoSueldo();

    /**
     * Cada tipo de investigador trabaja de forma distinta.
     */
    public abstract void trabajar();
}
