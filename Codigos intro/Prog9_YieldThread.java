
public class Prog9_YieldThread extends Thread{

    public Prog9_YieldThread(String nombre){
        super(nombre);
    }

    @Override
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println(getName()+" "+i);
            Thread.yield();
        }
    }

    public static void main(String[] args){
        new Prog9_YieldThread("Proceso A").start();
        new Prog9_YieldThread("Proceso B").start();
    }
}
