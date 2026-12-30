package repasando1ev;
import java.util.concurrent.TimeUnit;


public class ProductorConsumidor {

    public static void ejecMain() throws InterruptedException{


                // 1. Creamos la barra del bar (el recurso compartido)
                Almacen barra = new Almacen();

                // 2. Creamos el hilo del Cocinero (Productor) usando una Lambda
                Thread cocinero = new Thread(() -> {
                    for (int i = 1; i <= 5; i++) {
                        try {
                            barra.producir(i); // Produce los platos del 1 al 5
                            Thread.sleep(800);  // El cocinero tarda un poco en hacer el siguiente plato
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                });

                // 3. Creamos el hilo del Camarero (Consumidor) usando una Lambda
                Thread camarero = new Thread(() -> {
                    for (int i = 1; i <= 5; i++) {
                        try {
                            barra.consumir();  // Retira los 5 platos
                            Thread.sleep(1200); // El camarero tarda un poco en servirlo al cliente
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                });

                // 4. ¡Arrancamos los motores!
                cocinero.start();
                camarero.start();
            }
        }

// --- AQUÍ ESTÁ TU CLASE ALMACEN ---
        class Almacen {
            private int producto = 0;
            private boolean disponible = false;

            public synchronized void consumir() throws InterruptedException {
                while (!disponible) {
                    System.out.println("CAMARERO: La barra está vacía... me toca esperar (wait).");
                    wait();
                }
                System.out.println("CAMARERO: He retirado el producto " + producto);
                disponible = false;
                notifyAll();
            }

            public synchronized void producir(int nuevoProducto) throws InterruptedException {
                while (disponible) {
                    System.out.println("COCINERO: La barra está llena... me toca esperar (wait).");
                    wait();
                }
                this.producto = nuevoProducto;
                System.out.println("COCINERO: He cocinado y puesto en la barra el producto " + nuevoProducto);
                disponible = true;
                notifyAll();
            }
        }
