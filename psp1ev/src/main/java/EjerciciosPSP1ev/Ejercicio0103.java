package EjerciciosPSP1ev;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio0103 {
    public static void main(String[] args) {
        List<Thread> hilos = new ArrayList<>();
        Thread hiloPrincipal = Thread.currentThread();

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Introduce el número de hilos a crear");
            int numHilos = sc.nextInt();

            for (int i = 1; i <= numHilos; i++) {
                hilos.add(new Thread(new Ejercicio01_03(i)));
            }

            for (Thread h : hilos) {
                h.start();
            }

            // Monitorización en el hilo principal cada segundo
            boolean hayVivos;
            do {
                hayVivos = false;
                for (Thread h : hilos) {
                    Thread.State estado = h.getState();
                    boolean vivo = h.isAlive();
                    if (vivo) {
                        hayVivos = true;
                    }
                    String marca = (estado == Thread.State.TIMED_WAITING) ? " [TIMED_WAITING]" : "";
                    System.out.println(h.getId() + "-" + h.getName() + "-" + estado + "-" + vivo + marca);
                }

                System.out.println(
                        hiloPrincipal.getId() + "-" + hiloPrincipal.getName() + "-" +
                                hiloPrincipal.getState() + "-" + hiloPrincipal.isAlive()
                );

                if (hayVivos) {
                    Thread.sleep(1000);
                }
            } while (hayVivos);

            for (Thread h : hilos) {
                h.join();
            }
        } catch (InterruptedException e) {
            for (Thread h : hilos) {
                h.interrupt();
            }
            Thread.currentThread().interrupt();
            System.out.println("Interrumpido: " + e);
        }

        System.out.println("Fin del programa");
    }
}

class Ejercicio01_03 implements Runnable{
    int numHilo;
    int numAlea = (int)(Math.random()*100);
    String nombreHilo;

    public Ejercicio01_03(int numHilos){
        this.numHilo = numHilos;
        this.nombreHilo = "Hilo " + numHilo;
        }

    @Override
    public void run(){
        try{
            System.out.println("El " + this.nombreHilo + " se ha lanzado");
            System.out.println(this.nombreHilo + ": Mostrando primos hasta el " + this.numAlea);

            for (int i = 1; i < this.numAlea+1; i++){
                if (this.esPrimo(i)){
                    System.out.println(this.nombreHilo + "-" + i + " es primo");
                }

                Thread.sleep((int)((Math.random()*500))+500);
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public boolean esPrimo(int num){
        int conteo = 0;
        for (int i = 1; i < num; i++){
            if (num%i==0){
                conteo++;
            }
        }
        // Refactor el return
        return (conteo < 2) && (num != 1);
    }
}