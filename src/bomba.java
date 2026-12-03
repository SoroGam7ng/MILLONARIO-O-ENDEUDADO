import java.util.Random;
import java.util.Scanner;

public class bomba {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        boolean haGanado = jugarBombaWordle(sc, r, 7);

        if (haGanado) {
            System.out.println("\nYOU WIN!!!");
        } else {
            System.out.println("\nYOU LOSE!!!");
        }

        sc.close();
    }

    // Bomba
    public static boolean jugarBombaWordle(Scanner sc, Random r, int maxIntentos) {
        int pinSecreto = r.nextInt(100, 1000);

        int numeroS1 = pinSecreto / 100;
        int numeroS2 = (pinSecreto / 10) % 10;
        int numeroS3 = pinSecreto % 10;

        System.out.println("\n################################################");
        System.out.println("##                                            ##");
        System.out.println("##   ######     #####     #####    ##   ##    ##");
        System.out.println("##   ##   ##   ##   ##   ##   ##   ### ###    ##");
        System.out.println("##   ######    ##   ##   ##   ##   ## # ##    ##");
        System.out.println("##   ##   ##   ##   ##   ##   ##   ##   ##    ##");
        System.out.println("##   ######     #####     #####    ##   ##    ##");
        System.out.println("##                                            ##");
        System.out.println("################################################");
        System.out.println("Adivina el PIN de 3 cifras (100-999). Tienes " + maxIntentos + " intentos.");
        System.out.println("En caso de que pongais un número fuera de rango, perderás un intento.");
        System.out.println("Leyenda: [OK] Sitio correcto | [?] Está en el PIN pero movido | [X] No está\n");

        for (int intento = 1; intento <= maxIntentos; intento++) {
            System.out.print("Intento " + intento + "."  + " -> Introduce PIN: ");
            int apuesta = sc.nextInt();

            if (apuesta < 100 || apuesta > 999) {
                System.out.println("PIN denegado. Debe estar entre 100 y 999. ¡Pierdes un intento!\n");
            } else {
                if (apuesta == pinSecreto) {
                    System.out.println("Pista:  " + numeroS1 + " [OK]  |  " + numeroS2 + " [OK]  |  " + numeroS3 + " [OK]");
                    System.out.println("¡BOMBA DESACTIVADA! ");
                    return true;
                }
            }

            int seleccion1 = apuesta / 100;
            int seleccion2 = (apuesta / 10) % 10;
            int seleccion3 = apuesta % 10;

            String pista1;
            if (seleccion1 == numeroS1) {
                pista1 = seleccion1 + " [OK]";
            } else if (seleccion1 == numeroS2 || seleccion1 == numeroS3) {
                pista1 = seleccion1 + " [?]";
            } else {
                pista1 = seleccion1 + " [X]";
            }

            String pista2;
            if (seleccion2 == numeroS2) {
                pista2 = seleccion2 + " [OK]";
            } else if (seleccion2 == numeroS1 || seleccion2 == numeroS3) {
                pista2 = seleccion2 + " [?]";
            } else {
                pista2 = seleccion2 + " [X]";
            }

            String pista3;
            if (seleccion3 == numeroS3) {
                pista3 = seleccion3 + " [OK]";
            } else if (seleccion3 == numeroS1 || seleccion3 == numeroS2) {
                pista3 = seleccion3 + " [?]";
            } else {
                pista3 = seleccion3 + " [X]";
            }

            System.out.println("Resultado: " + pista1 + "  |  " + pista2 + "  |  " + pista3 + "\n");
        }

        System.out.println("¡BOOM! GAME OVER :(");
        System.out.println("El PIN secreto era: " + pinSecreto);
        return false;
    }
}