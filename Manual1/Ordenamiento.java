import java.util.Random;
import java.util.Arrays;

class HiloDeBurbuja extends Thread {
    private int[] arreglo;

    public HiloDeBurbuja(String nombre, int[] arreglo) {
        super(nombre);
        this.arreglo = arreglo;
    }

    @Override
    public void run() {
        int n = arreglo.length, temp;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }

        System.out.println("\n>>> [" + getName() + "] ya termino de ordenar los datos.\n" + "El resultado es: "
                + Arrays.toString(arreglo));
    }
}

class HiloDeInsercion extends Thread {
    private int[] arreglo;

    public HiloDeInsercion(String nombre, int[] arreglo) {
        super(nombre);
        this.arreglo = arreglo;
    }

    @Override
    public void run() {
        int n = arreglo.length, clave;
        for (int i = 1; i < n; i++) {
            clave = arreglo[i];
            int j = i - 1;

            while (j >= 0 && arreglo[j] > clave) {
                arreglo[j + 1] = arreglo[j];
                j = j - 1;
            }
            arreglo[j + 1] = clave;
        }

        System.out.println("\n>>> [" + getName() + "] ya termino de ordenar los datos.\n"
                + "El resultado es: " + Arrays.toString(arreglo));
    }
}

class HiloDeQuickSort extends Thread {
    private int[] arreglo;

    public HiloDeQuickSort(String nombre, int[] arreglo) {
        super(nombre);
        this.arreglo = arreglo;
    }

    @Override
    public void run() {
        quicksort(arreglo, 0, arreglo.length - 1);

        System.out.println("\n>>> [" + getName() + "] ya termino de ordenar los datos.\n"
                + "El resultado es: " + Arrays.toString(arreglo));
    }

    private void quicksort(int[] arr, int bajo, int alto) {
        if (bajo < alto) {
            int pi = particionar(arr, bajo, alto);
            quicksort(arr, bajo, pi - 1);
            quicksort(arr, pi + 1, alto);
        }
    }

    private int particionar(int[] arreglo, int bajo, int alto) {
        int pivote = arreglo[alto], i = (bajo - 1), temp;

        for (int j = bajo; j < alto; j++) {
            if (arreglo[j] <= pivote) {
                i++;
                temp = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temp;
            }
        }

        temp = arreglo[i + 1];
        arreglo[i + 1] = arreglo[alto];
        arreglo[alto] = temp;

        return i + 1;
    }
}

public class Ordenamiento {
    public static void main(String[] args) {
        final int TAMANO = 100, MIN = 1, MAX = 1000;

        int[] arregloOriginal = new int[TAMANO];
        Random rand = new Random();

        for (int i = 0; i < TAMANO; i++) {
            arregloOriginal[i] = rand.nextInt((MAX - MIN) + 1) + MIN;
        }

        System.out.println("Este es el arreglo original desordenado, el cual contiene: " + TAMANO + " elementos");
        System.out.println(Arrays.toString(arregloOriginal));
        System.out.println("\nLanzando hilos de ordenamiento en paralelo...\n");

        int[] copiaBurbuja = arregloOriginal.clone();
        int[] copiaInsercion = arregloOriginal.clone();
        int[] copiaQuicksort = arregloOriginal.clone();

        HiloDeBurbuja hilo1 = new HiloDeBurbuja("HiloDeBurbuja", copiaBurbuja);
        HiloDeInsercion hilo2 = new HiloDeInsercion("HiloDeInsercion", copiaInsercion);
        HiloDeQuickSort hilo3 = new HiloDeQuickSort("HiloDeQuickSort", copiaQuicksort);

        hilo1.start();
        hilo2.start();
        hilo3.start();

        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException e) {
        }

        System.out.println("\nHan terminado los ordenamientos. Nos vemos!");
    }
}
