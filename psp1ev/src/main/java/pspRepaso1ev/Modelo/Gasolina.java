package pspRepaso1ev.Modelo;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Gasolina {
    public static void main(){
        List<Coche> parqueMovil = new ArrayList<>();
        List<Thread> ponerGasofa = new ArrayList<>();
        for (int i = 0; i<5;i++){
            parqueMovil.add(new Coche());
        }
        for (Coche c: parqueMovil){
            ponerGasofa.add(new Thread(c));
        }
        int hilo = 0;
        for (Thread t: ponerGasofa){
            hilo++;
            t.setName("Hilo" + hilo);
            t.start();
            try{
                t.wait();
                System.out.println(t.getName() + " LLENO");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class Coche implements  Runnable{
    int deposito = 0;
    int depositoCapacidad = 0;

    public Coche(){
        depositoCapacidad = (int)(Math.random()*100);
    }
    @Override
    public void run(){
        while (this.deposito < this.depositoCapacidad){
            this.deposito ++;
        }
    }
}

class Repostar implements Runnable{
    @Override
    public void run(){

    }
}
