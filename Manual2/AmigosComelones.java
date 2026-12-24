import java.util.Random;

class Cacerola {
    public int raciones;
    public int capacidadMaxima;
    public boolean cocineroAvisado;

    public Cacerola(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
        this.raciones = capacidadMaxima;
        this.cocineroAvisado = false;
    }
}

class Cocinero extends Thread {
    private Cacerola cacerola;
    private Random random = new Random();

    public Cocinero(String nombre, Cacerola cacerola) {
        super(nombre);
        this.cacerola = cacerola;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (cacerola) {
                while (cacerola.raciones > 0 || !cacerola.cocineroAvisado) {
                    try {
                        cacerola.wait();
                    } catch (InterruptedException e) {
                        ;
                    }
                }

                System.out.println("\n--- [" + getName() + "] se despertó y está rellenando el caldero con "
                        + cacerola.capacidadMaxima + " raciones...");

                try {
                    Thread.sleep(500 + random.nextInt(500));
                } catch (InterruptedException e) {
                    ;
                }

                cacerola.raciones = cacerola.capacidadMaxima;
                cacerola.cocineroAvisado = false;

                System.out.println("--- [" + getName() + "] rellenó el caldero (" + cacerola.raciones
                        + " raciones) y regresa a dormir.\n");

                cacerola.notifyAll();
            }
        }
    }
}

class Hermano extends Thread {
    private Cacerola cacerola;
    private Random random = new Random();

    public Hermano(String nombre, Cacerola cacerola) {
        super(nombre);
        this.cacerola = cacerola;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (cacerola) {
                while (cacerola.raciones == 0) {
                    if (!cacerola.cocineroAvisado) {
                        System.out.println(getName()
                                + " vio la cacerola vacía y fue a despertar al cocinero.");
                        cacerola.cocineroAvisado = true;
                        cacerola.notifyAll();
                    }

                    try {
                        cacerola.wait();
                    } catch (InterruptedException e) {
                        ;
                    }
                }

                cacerola.raciones--;
                System.out.println("[" + getName() + "] se sirvió una ración. (Quedan "
                        + cacerola.raciones + " raciones). Comiendo...");

                try {
                    Thread.sleep(300 + random.nextInt(400));
                } catch (InterruptedException e) {
                    ;
                }

                System.out.println("[" + getName() + "] terminó de comer su ración completa.");
            }

            System.out.println(getName() + " se pone a limpiar la casa.");
            try {
                Thread.sleep(1000 + random.nextInt(1500));
            } catch (InterruptedException e) {
                ;
            }
        }
    }
}

public class AmigosComelones {
    public static void main(String[] args) {
        int N = 5;
        int M = 3;

        System.out.println("Amigos comelones: " + N + " hermanos, cacerola de " + M + " raciones\n");

        Cacerola cacerola = new Cacerola(M);

        Cocinero cocinero = new Cocinero("Cocinero", cacerola);
        Hermano[] hermanos = new Hermano[N];

        for (int i = 0; i < N; i++) {
            hermanos[i] = new Hermano("Hermano " + (i + 1), cacerola);
        }

        cocinero.start();
        for (int i = 0; i < N; i++) {
            hermanos[i].start();
        }

        try {
            cocinero.join();
            for (int i = 0; i < N; i++) {
                hermanos[i].join();
            }
        } catch (InterruptedException e) {
            ;
        }
    }
}