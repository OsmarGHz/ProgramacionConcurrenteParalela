
import Jpmi.*;

public class Prefijo implements Proceso
  {
   CanalSimple canal_in, canal_out;
   Integer objInt;
   
   public Prefijo(Integer objInt, CanalSimple canal_in, CanalSimple canal_out)
     {
      this.canal_in=canal_in;
      this.canal_out=canal_out;
      this.objInt=objInt;
     }
   
   public void run()
     {
      canal_out.send(objInt);
      Id id=new Id(canal_in,canal_out);
      id.run();
     }
  }
  