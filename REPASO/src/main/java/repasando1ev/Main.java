package repasando1ev;

public class Main {
    public static void main(String[] args) {
        switch (args[0]){
            case "-a":
                //try {
                   CuentaBancaria.ejecMain();
               // ClaseContador1.main();
                /*} catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }*/
                break;
            default:
                System.out.println("Opción no reconocida: " + args[0]);
            break;
        }
        System.out.println("===== FIN DEL PROGRAMA =====");
    } // Cierre Main
    public static void imprimirError(String men,Exception e){
        System.out.println("ERROR "+men+": "+e);
    }
}
