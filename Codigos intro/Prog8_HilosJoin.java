
class Prog8_HilosJoin extends Thread{

    public Prog8_HilosJoin(String nombre){
        super(nombre);
    }

    @Override
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(getName()+" -> "+i);

            try{
                Thread.sleep(500);
            }catch(Exception e){}
        }
    }

    public static void main(String[] args) throws Exception{
        Thread t1=new Prog8_HilosJoin("Proceso A");
        Thread t2=new Prog8_HilosJoin("Proceso B");
        t1.start();
        t1.join();
        t2.start();
    }
}
