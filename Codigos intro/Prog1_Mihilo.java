
class Prog1_MiHilo extends Thread {

    @Override
    public void run() {
        System.out.println("Hola... Soy un hilo");
    }

    public static void main(String[] args) {
        Prog1_MiHilo hilo = new Prog1_MiHilo();
        hilo.start();
    }
}
