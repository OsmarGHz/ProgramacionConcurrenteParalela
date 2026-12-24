
public class Prog10_NamePriority extends Thread{

    @Override
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println(getName()+" prioridad "+getPriority());
        }
    }

    public static void main(String[] args){
        Prog10_NamePriority h1=new Prog10_NamePriority();
        Prog10_NamePriority h2=new Prog10_NamePriority();
        Prog10_NamePriority h3=new Prog10_NamePriority();

        h1.setName("Alta");
        h2.setName("Normal");
        h3.setName("Baja");

        h1.setPriority(Thread.MAX_PRIORITY);
        h2.setPriority(Thread.NORM_PRIORITY);
        h3.setPriority(Thread.MIN_PRIORITY);

        h1.start();
        h2.start();
        h3.start();
    }
}
