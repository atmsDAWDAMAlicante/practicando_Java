package repasando1ev;

public class MetodoJoin {
    public static void ejecMain(){
        Thread t = new Thread(()->{
            int contador = 0;
            int vuelta = 1;
            while (contador < 100) {
                try {
                    int num = (int) (Math.random() * 10);
                        Thread.sleep(500);
                    contador += num;
                    vuelta++;
                        System.out.println("MAIN: vuelta " + vuelta + ": " + num + " + " + contador);

                    } catch (InterruptedException e) {
                        Main.imprimirError("Lambda Thread", e);
                    }
                }

        });
        Thread c = new Thread(new ContadorJoin());
        t.start();
        c.start();
        //t.interrupt();
        try{
        c.join();
        } catch (InterruptedException e) {
            Main.imprimirError("Lambda Thread", e);
        }
    }
}
class ContadorJoin implements Runnable{
    @Override
    public void run(){
        int contador = 0;
        int vuelta = 1;
        while (contador < 100) {
            try {
                int num =  (int)(Math.random()*10);
                Thread.sleep(500);

                contador += num;
                vuelta++;
                System.out.println("RUN: vuelta " + vuelta + ": " + num + " + " + contador);

            } catch (InterruptedException e) {
                Main.imprimirError("Lambda Thread", e);
            }
        }
    }
}
