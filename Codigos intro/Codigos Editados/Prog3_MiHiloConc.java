
public class Prog3_MiHiloConc extends Thread {

        public Prog3_MiHiloConc(String nombre) {
            super(nombre);
        }

        @Override
        public void run() {
            for(int i=1;i<=5;i++){
                System.out.println(getName()+ " -> Mensaje "+ i);
                try{
                    Thread.sleep(500);
                }catch(Exception e){}
            }
        }

    public static void main(String[] args) {
        Thread h1 = new Prog3_MiHiloConc("Hilo-1");
        Thread h2 = new Prog3_MiHiloConc("Hilo-2");
        Thread h3 = new Prog3_MiHiloConc("Hilo-3");

        h1.start();
        h2.start();
        h3.start();
        //para habilitar acentos en consola colocar chcp 65001
        System.out.println("MAIN FINALIZ\u00d3...");
    }
}
