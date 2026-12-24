
import Jpmi.*;

public class Suc implements Proceso
 {
  public CanalSimple canal_in, canal_out;
  public Integer objInt;
  
  public Suc(CanalSimple canal_in, CanalSimple canal_out)
   {
    this.canal_in=canal_in;
    this.canal_out=canal_out;
   }
   
  public void run()
    {
     
     while(true)
     	{
         objInt=(Integer)canal_in.receive();
         objInt=objInt+1;
         canal_out.send(objInt);
        }
    }
 }
 