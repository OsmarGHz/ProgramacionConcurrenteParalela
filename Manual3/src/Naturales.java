import Jpmi.*;

public class Naturales implements Proceso {
    public CanalSimple canal_out;

    public Naturales(CanalSimple canal_out) {
        this.canal_out = canal_out;
    }

    public void run() {
        Integer ObjInt = 0;
        CanalSimple a = new CanalSimple();
        CanalSimple b = new CanalSimple();
        CanalSimple c = new CanalSimple();

        Paralelo par = new Paralelo(new Proceso[] {
                new Delta(b, canal_out, c),
                new Suc(c, a),
                new Prefijo(ObjInt, a, b)
        });
        par.run();
    }
}