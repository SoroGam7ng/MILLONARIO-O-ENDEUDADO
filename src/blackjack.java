import java.util.Random;
import java.util.Scanner;

public class blackjack {
    public static boolean jugarBlackjack(Scanner sc, Random r, int limite) {
        System.out.println("\n#############################################################################");
        System.out.println("#                                                                           #");
        System.out.println("#   #####   #        ###    ####  #   #      #####    ###    ####  #   #    #");
        System.out.println("#   #    #  #       #   #  #      #  #           #   #   #  #      #  #     #");
        System.out.println("#   #####   #       #####  #      ###            #   #####  #      ###      #");
        System.out.println("#   #    #  #       #   #  #      #  #       #   #   #   #  #      #  #     #");
        System.out.println("#   #####   ######  #   #   ####  #   #       ###    #   #   ####  #   #    #");
        System.out.println("#                                                                             #");
        System.out.println("###############################################################################");
        System.out.println("Cartas del 1 al 11 (As = 11). Si sacas 10 y 11 de inicio, ¡BLACKJACK DIRECTO!\n");

        int carta1 = r.nextInt(1, 12);
        int carta2 = r.nextInt(1, 12);
        int puntosJugador = carta1 + carta2;

        System.out.println("Tus dos primeras cartas son: [" + carta1 + "] y [" + carta2 + "] -> Total: " + puntosJugador);

        if ((carta1 == 10 && carta2 == 11) || (carta1 == 11 && carta2 == 10)) {
            System.out.println("¡¡¡BLACKJACK NATURAL (10 + 11)!!! Ganas la mano de golpe.");
            return true;
        }

        if (puntosJugador > limite) {
            puntosJugador -= 10;
            System.out.println("Tenías dos Ases; uno pasa a valer 1. Tu total ajustado es: " + puntosJugador);
        }

        int decision = 1;
        while (decision == 1 && puntosJugador < limite) {
            System.out.print("¿Qué haces? (1. Pedir carta / 2. Plantarse): ");
            decision = sc.nextInt();

            while (decision < 1 || decision > 2) {
                System.out.print("Opción no válida. Elige 1 (Pedir) o 2 (Plantarse): ");
                decision = sc.nextInt();
            }

            if (decision == 1) {
                int nuevaCarta = r.nextInt(1, 12);
                puntosJugador += nuevaCarta;
                System.out.println("-> Sacas un [" + nuevaCarta + "]. Total: " + puntosJugador + "\n");
            }
        }

        if (puntosJugador > limite) {
            System.out.println("¡TE HAS PASADO DE " + limite + "! Pierdes la apuesta.");
            return false;
        }

        System.out.println("\nTe plantas con " + puntosJugador + " puntos. Turno de la Banca...");

        int puntosBanca = r.nextInt(1, 12);
        while (puntosBanca < 17) {
            int cartaBanca = r.nextInt(1, 12);
            puntosBanca += cartaBanca;
            System.out.println("La Banca saca un [" + cartaBanca + "] (Total Banca: " + puntosBanca + ")");
        }

        if (puntosBanca > limite || puntosJugador > puntosBanca) {
            System.out.println("-> ¡GANAS A LA BANCA! (" + puntosJugador + " frente a " + puntosBanca + ")");
            return true;
        } else {
            System.out.println("-> GANA LA BANCA (" + puntosBanca + " frente a " + puntosJugador + ")");
            return false;
        }
    }
}