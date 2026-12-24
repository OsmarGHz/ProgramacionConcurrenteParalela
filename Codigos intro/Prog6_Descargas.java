
import java.util.Random;

class Prog6_Descargas extends Thread{

    Random random=new Random();

    public Prog6_Descargas(String archivo){
        super(archivo);
    }

    @Override
    public void run(){
        for(int i=0;i<=100;i+=10){
            System.out.printf("%s : %d %% \n",getName(),i);

            try{
                Thread.sleep(random.nextInt(600));
            }catch(Exception e){}
        }
        System.out.println(getName()+" descargado.");
    }

    public static void main(String[] args){
        new Prog6_Descargas("Video.mp4").start();
        new Prog6_Descargas("Libro.pdf").start();
        new Prog6_Descargas("Juego.iso").start();
    }
}
