import Jpmi.*;

public class Display implements Proceso {
    public CanalSimple canal_in;
    public Integer objInt;

    public Display(CanalSimple canal_in) {
        this.canal_in = canal_in;
    }

    public void run() {
        objInt = (Integer) canal_in.receive();
        while (objInt < 200) {
            System.out.println(objInt);
            objInt = (Integer) canal_in.receive();
        }
        System.exit(0);
    }
}