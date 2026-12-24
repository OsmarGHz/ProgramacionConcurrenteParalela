
import java.util.Random;

class Prog5_Cajero extends Thread{

    Random random=new Random();

    public Prog5_Cajero(String nombre){
        super(nombre);
    }

    @Override
    public void run(){
        for(int cliente=1;cliente<=5;cliente++){
            System.out.println(getName()+" atiende al cliente "+cliente);

            try{
                Thread.sleep(random.nextInt(2000));
            }catch(Exception e){}

            System.out.println(getName()+" terminó cliente "+cliente);
        }
    }

    public static void main(String[] args){
        new Prog5_Cajero("Cajero 1").start();
        new Prog5_Cajero("Cajero 2").start();
        new Prog5_Cajero("Cajero 3").start();
    }
}
