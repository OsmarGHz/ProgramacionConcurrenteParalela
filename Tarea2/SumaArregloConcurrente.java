import java.util.Random;
import java.util.Scanner;

// Recurso compartido que administra el índice de las casillas
class RecursoIndice {
    private int indice = 0;
    private final int totalCasillas;

    public RecursoIndice(int totalCasillas) {
        this.totalCasillas = totalCasillas;
    }

    // synchronized evita condiciones de carrera y hace que 2 hilos no tomen la
    // misma casilla
    public synchronized int obtenerSiguienteIndice() {
        if (indice < totalCasillas) {
            int actual = indice;
            indice++;
            return actual;
        }
        return -1;
    }
}

class HiloSumador extends Thread {
    private final int[] arreglo;
    private final RecursoIndice controlIndice;
    private int sumaParcial;
    private int casillasProcesadas;

    public HiloSumador(String nombre, int[] arreglo, RecursoIndice controlIndice) {
        super(nombre);
        this.arreglo = arreglo;
        this.controlIndice = controlIndice;
        this.sumaParcial = 0;
        this.casillasProcesadas = 0;
    }

    @Override
    public void run() {
        while (true) {
            int casilla = controlIndice.obtenerSiguienteIndice();
            if (casilla == -1) {
                break;
            }

            sumaParcial += arreglo[casilla];
            casillasProcesadas++;

            // Pausa breve para forzar cambios de contexto entre hilos
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println(getName() + " terminó -> Casillas: " + casillasProcesadas + ", Suma: " + sumaParcial);
    }

    public int getSumaParcial() {
        return sumaParcial;
    }

    public int getCasillasProcesadas() {
        return casillasProcesadas;
    }
}

public class SumaArregloConcurrente {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Tamaño del arreglo (N): ");
        int n = scanner.nextInt();

        System.out.print("Número de hilos (K): ");
        int k = scanner.nextInt();

        if (k <= 0 || k >= n) {
            System.out.println("Lo sentimos, K debe ser mayor a 0 y menor a N.");
            scanner.close();
            return;
        }

        int[] arreglo = new int[n];
        int sumaVerificacionSecuencial = 0;
        for (int i = 0; i < n; i++) {
            arreglo[i] = random.nextInt(100) + 1;
            sumaVerificacionSecuencial += arreglo[i];
        }

        System.out.println("\nProcesando el arreglo con " + k + " hilos...\n");

        RecursoIndice controlIndice = new RecursoIndice(n);
        HiloSumador[] hilos = new HiloSumador[k];

        for (int i = 0; i < k; i++) {
            hilos[i] = new HiloSumador("Hilo " + (i + 1), arreglo, controlIndice);
        }

        // Arrancamos los hilos para que trabajen en paralelo
        for (int i = 0; i < k; i++) {
            hilos[i].start();
        }

        // Esperamos a que todos terminen antes de calcular el total
        for (int i = 0; i < k; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                System.err.println("Lo sentimos, algo pasó esperando al hilo: " + hilos[i].getName());
            }
        }

        int sumaTotalHilos = 0;
        int totalCasillasContadas = 0;
        for (int i = 0; i < k; i++) {
            sumaTotalHilos += hilos[i].getSumaParcial();
            totalCasillasContadas += hilos[i].getCasillasProcesadas();
        }

        System.out.println("\n--- Resultados ---");
        System.out.println("Casillas sumadas: " + totalCasillasContadas + " de " + n);
        System.out.println("Suma con hilos: " + sumaTotalHilos);
        System.out.println("Suma secuencial (control): " + sumaVerificacionSecuencial);

        if (sumaTotalHilos == sumaVerificacionSecuencial && totalCasillasContadas == n) {
            System.out.println("Bieeen, las sumas coinciden!");
        } else {
            System.out.println("Oops, las sumas no coinciden.");
        }

        scanner.close();
    }
}