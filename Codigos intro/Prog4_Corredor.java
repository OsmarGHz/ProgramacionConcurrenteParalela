
import java.util.Random;

class Prog4_Corredor extends Thread{

    private Random random = new Random();

    public Prog4_Corredor(String nombre){
        super(nombre);
    }

    @Override
    public void run(){

        int distancia=0;

        while(distancia<100){
            distancia += random.nextInt(10)+1;
            System.out.printf("%s avanza a %d metros\n", getName(),distancia);

            try{
                Thread.sleep(random.nextInt(500));
            }catch(Exception e){}

        }
        System.out.println(getName()+" llegó a la meta.");
    }

    public static void main(String[] args){
        new Prog4_Corredor("ARTURO").start();
        new Prog4_Corredor("TERE").start();
        new Prog4_Corredor("ALICIA").start();
        new Prog4_Corredor("RODRIGO").start();
    }
}

    
