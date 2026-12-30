package pspRepaso1ev.Modelo;

import pspRepaso1ev.Vista.VistaOutput;



public class Basico {

    public static void basico() {
    Thread t = new Thread(new TostadoraMagefesa("TOSTADORA MAGEFESA: "));
    t.setName("TOSTADORA MAGEFESA: ");

    Runnable r = (()->{
        try {
            for (int i = 0; i < 10; i++) {
                VistaOutput.mostrarMensaje("Cafetera de Juan Valdes nº " + i);
                Thread.sleep(500);
            }
        }catch(InterruptedException e){
            VistaOutput.mostrarError("runnable de Cafetera", e);
        }

    });
    t.start();
    r.run();
        try {t.join();}catch(InterruptedException e){
            VistaOutput.mostrarError("el join", e);}



    } // CIERRA EL MAIN DE BASICA: basico ()
} // CIERRA CLASE BÁSICA

class TostadoraMagefesa implements Runnable{
String nombre;
public TostadoraMagefesa(String nombre){
    this.nombre = nombre;
}

    @Override
    public void run() {
        try {

            for (int i = 0; i < 3; i++) {
                VistaOutput.mostrarMensaje(this.nombre + i);
                Thread.sleep(500);
                }
            }catch(InterruptedException e){
                VistaOutput.mostrarError("runnable de Tostadora", e);
            }
        } // Cierra el RUN

        } // Cierra la clase TostadorMagefesa


