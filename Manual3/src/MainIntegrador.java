import Jpmi.*;

public class MainIntegrador {
    public static void main(String args[]) {
        CanalSimple out = new CanalSimple();

        Paralelo par = new Paralelo(new Proceso[] {
                new Integrador(out),
                new Display(out)
        });
        par.run();
    }
}