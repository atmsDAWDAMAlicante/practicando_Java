package repasando1ev;

import java.util.concurrent.locks.ReentrantLock;
public class Examen {
    public static void main(String[] args) throws InterruptedException {
        TanqueCombustible tanque = new TanqueCombustible(1000, 1000);
        Thread motorPrincipal = new Thread(new SistemaNave(tanque, "Motor principal", 500, true));
        Thread motorManiobra = new Thread(new SistemaNave(tanque, "Motor de maniobra", 400, false));
        Thread sistemaVida = new Thread(new SistemaNave(tanque, "Soporte vital", 100, true));
        motorPrincipal.start();
        motorManiobra.start();
        sistemaVida.start();
        motorPrincipal.join();
        motorManiobra.join();
        sistemaVida.join();
        System.out.println("Nivel final de combustible: " + tanque.getNivel());
    }
}
class SistemaNave implements Runnable {
    private final TanqueCombustible tanque;
    private final String nombreSistema;
    private boolean emergencia = false;
    private final int consumo;
    public SistemaNave(TanqueCombustible tanque, String nombreSistema, int consumo, boolean emergencia) {
        this.tanque = tanque;
        this.nombreSistema = nombreSistema;
        this.consumo = consumo;
        this.emergencia = emergencia;
    }
    @Override
    public void run() {
        if(emergencia){
            tanque.consumirConAlertaEmergencia(consumo);
        } else {
            tanque.consumir(consumo);
        }
    }
}
class TanqueCombustible {
    private ReentrantLock lock = new ReentrantLock();
    private int nivel;
    public int getNivel() {
        lock.lock();
        try{
            return nivel;
        } finally {
            lock.unlock();
        }
    }
    private
    final int capacidadMaxima;
    public TanqueCombustible(int nivelInicial, int capacidadMaxima) {
        this.nivel = nivelInicial;
        this.capacidadMaxima = capacidadMaxima;
    }
    public boolean consumir(int cantidad) {
        lock.lock();
        try{
            if (nivel >= cantidad) {
                nivel -= cantidad;
                System.out.println("Combustible consumido: " + cantidad + ". Nivel actual: " + nivel);
                return true;
            } else {
                System.out.println("Combustible insuficiente. Nivel actual: " + nivel);
                return false;
            }
        } finally {
            lock.unlock();
        }
    }
    public void repostar(int cantidad) {
        lock.lock();
        try{
            int espacioLibre = capacidadMaxima - nivel;
            int cantidadReal = Math.min(cantidad, espacioLibre);
            nivel += cantidadReal;
            System.out.println("Repostados " + cantidadReal + " litros. Nivel: " + nivel);
        } finally {
            lock.unlock();
        }
    }
    // Si el nivel baja de un 20% de la capacidad, se activa
// automáticamente el repostaje de emergencia desde esta misma clase
    public boolean consumirConAlertaEmergencia (int cantidad) {
        lock.lock();
        try{
            boolean exito = consumir(cantidad);
            if (nivel < capacidadMaxima * 0.2) {
                System.out.println("¡Nivel crítico! Activando repostaje de emergencia...");
                repostar(capacidadMaxima / 2);
            }
            return exito;
        } finally {
            lock.unlock();
        }
    }
}