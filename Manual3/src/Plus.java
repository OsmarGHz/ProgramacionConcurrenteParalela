import Jpmi.*;

public class Plus implements Proceso {
    public CanalSimple in1;
    public CanalSimple in2;
    public CanalSimple out;
    public Integer num1, num2, suma;

    public Plus(CanalSimple in1, CanalSimple in2, CanalSimple out) {
        this.in1 = in1;
        this.in2 = in2;
        this.out = out;
    }

    public void run() {
        while (true) {
            Lee lee1 = new Lee(in1);
            Lee lee2 = new Lee(in2);
            Proceso par = new Paralelo(new Proceso[] {
                    lee1,
                    lee2
            });
            par.run();

            num1 = lee1.getMsg();
            num2 = lee2.getMsg();
            suma = num1 + num2;

            out.send(suma);
        }
    }
}