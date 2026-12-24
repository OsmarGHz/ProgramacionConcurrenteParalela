
public class Prog7_EstadosThread extends Thread{

    @Override
    public void run(){
       try{
           Thread.sleep(3000);
          }catch(Exception e){}

    }

    public static void main(String[] args) throws Exception{
        Prog7_EstadosThread t=new Prog7_EstadosThread();
        System.out.println(t.getState());

        t.start();
        System.out.println(t.getState());

        Thread.sleep(500);
        System.out.println(t.getState());

        t.join();
        System.out.println(t.getState());
    }
}
