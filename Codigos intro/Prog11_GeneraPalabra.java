
import java.util.Scanner;

public class Prog11_GeneraPalabra extends Thread{
	char c;

    public Prog11_GeneraPalabra(char c){
       this.c=c;
    }

    public void run(){
       System.out.print(c);
    }

    public static void main(String args[]){
       Scanner lee=new Scanner(System.in);
       System.out.print("Escribe una palabra: ");
       String palabra = lee.nextLine();
       System.out.print("\n");
   
       Prog11_GeneraPalabra[] hilos=new Prog11_GeneraPalabra[palabra.length()];
       
       for(int i=0;i<palabra.length();i++){
            hilos[i]=new Prog11_GeneraPalabra(palabra.charAt(i));
       }

       for(int i=0;i<palabra.length();i++){ hilos[i].start();} 

       for(int i=0;i<palabra.length();i++){
       	   try{
       	   	  hilos[i].join();
       	      }catch(InterruptedException e){}  
       }
       System.out.print("\n");
    }
}
