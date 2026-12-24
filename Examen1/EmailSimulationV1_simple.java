import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

class Enviadores extends Thread {
    String nomReceptor;

    Enviadores(String nomEnviador, String nomReceptor) {
        super(nomEnviador);
        this.nomReceptor = nomReceptor;
    }

    public void run() {
        String mensaje = "Hola " + nomReceptor + " te saluda el Hilo " + getName();
        System.out.println("Hilo " + getName() + " escribiendo correo al Hilo " + nomReceptor);
        try {
            FileWriter fw = new FileWriter(nomReceptor + ".txt");
            fw.write(mensaje);
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

// Hilo "receptor": lee el archivo de texto y muestra el correo
class Receiver extends Thread {

    Receiver(String nomReceptor) {
        super(nomReceptor); // el nombre del hilo (R1, R2, R3 o R4)
    }

    public void run() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(getName() + ".txt"));
            String contenido = br.readLine();
            br.close();
            System.out.println("Hilo " + getName() + " leyendo correo: \"" + contenido + "\"");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

public class EmailSimulationV1_simple {

    public static void main(String[] args) throws InterruptedException {

        // Objeto para generar números aleatorios

        Random rnd = new Random();

        // Nombres originales de los hilos

        String[] nombresEnviadores = { "E1", "E2", "E3", "E4" };

        String[] nombresReceptores = { "R1", "R2", "R3", "R4" };

        // =========================================================

        // MEZCLAR ALEATORIAMENTE LOS ENVIADORES

        // =========================================================

        for (int i = 0; i < 4; i++) {

            // Elegimos una posición aleatoria desde i hasta 3

            int j = i + rnd.nextInt(4 - i);

            // Intercambiamos los elementos de las posiciones i y j

            String aux = nombresEnviadores[i];

            nombresEnviadores[i] = nombresEnviadores[j];

            nombresEnviadores[j] = aux;

        }

        // =========================================================

        // MEZCLAR ALEATORIAMENTE LOS RECEPTORES

        // =========================================================

        for (int i = 0; i < 4; i++) {

            // Elegimos una posición aleatoria desde i hasta 3

            int j = i + rnd.nextInt(4 - i);

            // Intercambiamos los elementos de las posiciones i y j

            String aux = nombresReceptores[i];

            nombresReceptores[i] = nombresReceptores[j];

            nombresReceptores[j] = aux;

        }

        // Mostrar el orden aleatorio obtenido

        System.out.println("Orden de enviadores:");

        for (int i = 0; i < 4; i++) {

            System.out.print(nombresEnviadores[i] + " ");

        }

        System.out.println();

        System.out.println("Orden de receptores:");

        for (int i = 0; i < 4; i++) {

            System.out.print(nombresReceptores[i] + " ");

        }

        System.out.println("\n");

        // =========================================================

        // CREAR LOS HILOS ENVIADORES

        // =========================================================

        Enviadores[] enviadores = new Enviadores[4];

        for (int i = 0; i < 4; i++) {

            // Cada enviador se relaciona con un receptor diferente

            enviadores[i] = new Enviadores(

                    nombresEnviadores[i],

                    nombresReceptores[i]

            );

        }

        // =========================================================

        // COBEGIN

        // Los 4 enviadores comienzan en paralelo

        // =========================================================

        for (int i = 0; i < 4; i++) {

            enviadores[i].start();

        }

        // =========================================================

        // COEND

        // Esperamos a que terminen los 4 enviadores

        // =========================================================

        for (int i = 0; i < 4; i++) {

            enviadores[i].join();

        }

        // =========================================================

        // CREAR LOS HILOS RECEPTORES

        // =========================================================

        Receiver[] receptores = new Receiver[4];

        for (int i = 0; i < 4; i++) {

            // Los receptores siguen llamándose R1, R2, R3 y R4

            receptores[i] = new Receiver("R" + (i + 1));

        }

        // =========================================================

        // COBEGIN

        // Los 4 receptores comienzan en paralelo

        // =========================================================

        for (int i = 0; i < 4; i++) {

            receptores[i].start();

        }

        // =========================================================

        // COEND

        // Esperamos a que terminen los 4 receptores

        // =========================================================

        for (int i = 0; i < 4; i++) {

            receptores[i].join();

        }

    }

}
