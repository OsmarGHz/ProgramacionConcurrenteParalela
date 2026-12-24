
class Prog2_MiHilo implements Runnable {

    @Override
    public void run() {
        System.out.println("Hola... Soy un hilo");
    }

    public static void main(String[] args) {
        Thread hilo = new Thread(new Prog2_MiHilo());
        hilo.start();
    }
}
