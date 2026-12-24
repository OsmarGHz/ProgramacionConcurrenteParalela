import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Enviadores extends Thread {
    public String nombre;
    public String nomArch;
    public String msg;

    public Enviadores(String nombre, String nomArch, String msg) {
        this.nombre = nombre;
        this.nomArch = nomArch;
        this.msg = msg;
    }

    @Override
    public void run() {
        System.out.println("Hola");
        try {
            FileWriter leerArchivo = new FileWriter(nomArch + ".txt");
            leerArchivo.write(msg);
            leerArchivo.close();
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

}