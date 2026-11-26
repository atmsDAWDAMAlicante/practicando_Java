package repasando1ev;

public class ClaseContador1 {
    public static void ejecMain() {
        Contador c = new Contador();
        // Lanzamos 5 hilos contador

        for(int i = 1; i <= 5; i++){
            Thread t = new Thread(c);
            t.setName("Hilo " + i);
            t.start();
        }
    }
}

class Contador implements Runnable{

    private int contador = 0;

    @Override
    public void run() {
        for(int i = 0; i < 100; i++){
            contador++;
        }
        System.out.println(
                "Finalizado el hilo " + Thread.currentThread().getName() +
                        ". El valor del contador es " + contador);
    }
}