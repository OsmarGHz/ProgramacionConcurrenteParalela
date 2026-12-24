
import Jpmi.*;

public class Delta implements Proceso
 {
  CanalSimple canal_in, canal_out1, canal_out2;
  Integer objInt;
  
  public Delta(CanalSimple canal_in, CanalSimple canal_out1, CanalSimple canal_out2)
    {
     this.canal_in=canal_in;
     this.canal_out1=canal_out1;
     this.canal_out2=canal_out2;
    }
    
  public void run()
    {
     while(true)
     	{
         objInt=(Integer)canal_in.receive();
         
         Paralelo par=new Paralelo(new Proceso[]{
     	      new Escribe(canal_out1,objInt),
     	      new Escribe(canal_out2,objInt),
         });
       
         par.run();	
        }
    }
 }
 