package net.salesianos.investigadores;

/**
 * Clase Matematico: trabaja siempre con matrices 3x3.
 * Extiende de Investigador y añade comportamiento propio.
 */
public class Matematico extends Investigador {

    private int[][] matriz; // matriz 3x3 con resultados actuales

    /**
     * Constructor del matemático.
     * Inicializa la matriz con valores por defecto.
     */
    public Matematico(String nombre, double sueldo) {
        super(nombre, "Matemático", sueldo);

        // Matriz inicial 3x3
        matriz = new int[][] {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
    }

    // MÉTODOS PROPIOS

    /**
     * Trabajar con un número entero:
     * Multiplica toda la matriz por ese número.
     */
    public void trabajar(int numero) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] *= numero;
            }
        }
    }

    /**
     * Trabajar con otra matriz 3x3:
     * Suma ambas matrices.
     */
    public void trabajar(int[][] otraMatriz) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] += otraMatriz[i][j];
            }
        }
    }

    /**
     * Implementación del método abstracto trabajar().
     * Aquí solo mostramos un mensaje general.
     */
    @Override
    public void trabajar() {
        System.out.println("El matemático está trabajando con matrices 3x3.");
    }

    /**
     * Estado del sueldo:
     * Si es menor a 1800€, solicita aumento.
     */
    @Override
    public String estadoSueldo() {
        if (sueldo < 1800) {
            return "Sueldo insuficiente. Solicitar aumento.";
        }
        return "Sueldo correcto.";
    }

    /**
     * Muestra la matriz actual por pantalla.
     */
    public void mostrarMatriz() {
        System.out.println("Matriz actual:");
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
}
