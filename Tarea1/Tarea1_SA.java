class HiloQueSuma extends Thread {
    private int[] arreglo; // Este hace referencia al arreglo compartido
    private int inicio, fin; // Desde el indice de inicio se empieza a sumar
    private long sumaActual; // Para resultado

    public HiloQueSuma(String nombre, int[] arr, int inicio, int fin) {
        super(nombre); // Con esto el constructor recibe el nombre de parametro
        this.arreglo = arr;
        this.inicio = inicio;
        this.fin = fin;
        this.sumaActual = 0;
    }

    @Override
    public void run() {
        for (int i = inicio; i < fin; i++) { // Con esto sumamos las casillas correspondientes del arreglo
            sumaActual += arreglo[i];
        }

        System.out.println(getName() + " : " + sumaActual);
    }

    public long getSumaActual() {
        return sumaActual;
    }
}

public class Tarea1_SA {
    public static void main(String[] args) throws Exception {
        int N = 100, numeroDeHilos = 4, tamanoBloque = N / numeroDeHilos;
        int[] arr = new int[N];
        HiloQueSuma[] hilos = new HiloQueSuma[numeroDeHilos];
        long totalDeLaSuma = 0, sumaGauss = 0;

        for (int i = 0; i < N; i++) {
            arr[i] = i + 1;
        }

        for (int i = 0; i < numeroDeHilos; i++) {
            int inicio, fin;
            inicio = i * tamanoBloque;

            if (i == (numeroDeHilos - 1))
                fin = N;
            else
                fin = (i + 1) * tamanoBloque;

            hilos[i] = new HiloQueSuma("Hilo: " + (i + 1), arr, inicio, fin);
        }

        for (int i = 0; i < numeroDeHilos; i++)
            hilos[i].start();

        for (int i = 0; i < numeroDeHilos; i++)
            hilos[i].join();

        for (int i = 0; i < numeroDeHilos; i++)
            totalDeLaSuma += hilos[i].getSumaActual();

        System.out.println("*****Total De La Suma dentro del main es: " + totalDeLaSuma + "*****");

        // Y ahora comprobamos con la formulita de Gauss
        sumaGauss = (((long) N) * (N + 1)) / 2;
        System.out.println("*****Y con la formula de gauss: " + sumaGauss + "*****");
    }
}