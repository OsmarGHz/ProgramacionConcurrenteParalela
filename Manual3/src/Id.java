
import Jpmi.*;

public class Id implements Proceso {
  CanalSimple canal_in, canal_out;
  Integer objInt;

  public Id(CanalSimple canal_in, CanalSimple canal_out) {
    this.canal_in = canal_in;
    this.canal_out = canal_out;
  }

  public void run() {
    while (true) {
      objInt = (Integer) canal_in.receive();
      canal_out.send(objInt);
    }
  }
}
