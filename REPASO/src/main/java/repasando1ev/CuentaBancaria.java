package repasando1ev;

public class CuentaBancaria {
    public static void ejecMain()  {//throws InterruptedException{
       Cuenta c = new Cuenta();
        HiloIngreso hi = new HiloIngreso(c);
        HiloReintegro hr = new HiloReintegro(c);

        Thread ti = new Thread(hi);
        Thread tr = new Thread(hr);

        // Lanzamos los hilos
        ti.start();
        tr.start();

        try {
            // Esperamos a que los dos hilos finalicen
            ti.join();
            tr.join();
       } catch (InterruptedException e){
           System.out.println(e);
       }
        System.out.println("Saldo final: " + c.getSaldo());
    }
}

class Cuenta {
    private double saldo = 0;
    public double getSaldo(){return saldo;}
    public void ingresar (double cantidad){
        saldo += cantidad;
    }
    public void reintegrar (double cantidad){
        saldo -= cantidad;
    }

}

class HiloIngreso implements Runnable {
    private Cuenta cuenta;
    public HiloIngreso(Cuenta cuenta) {this.cuenta = cuenta;}

    @Override
    public void run() {
        for(int i = 0; i < 1000; i++) {
            // Este hilo ingresa 1000 veces 100€
            synchronized (cuenta) {
                cuenta.ingresar(100);
            }
        }
    }
}

class HiloReintegro implements Runnable {
    private Cuenta cuenta;
    public HiloReintegro(Cuenta cuenta) {this.cuenta = cuenta;}

    @Override
    public void run() {
        for(int i = 0; i < 1000; i++) {
            // Este hilo retira 1000 veces 100€
            synchronized (cuenta) {
                cuenta.reintegrar(100);
            }
        }
    }
}
