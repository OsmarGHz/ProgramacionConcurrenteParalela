import Jpmi.*;

public class Integrador implements Proceso {
    public CanalSimple out;

    public Integrador(CanalSimple out) {
        this.out = out;
    }

    public void run() {
        Integer cero = 0;
        CanalSimple in = new CanalSimple();
        CanalSimple a = new CanalSimple();
        CanalSimple b = new CanalSimple();
        CanalSimple c = new CanalSimple();

        Paralelo par = new Paralelo(new Proceso[] {
                new Naturales(in),
                new Plus(in, a, b),
                new Delta(b, out, c),
                new Prefijo(cero, c, a)
        });
        par.run();
    }
}