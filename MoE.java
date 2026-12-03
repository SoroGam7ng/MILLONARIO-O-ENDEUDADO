import java.util.Random;
import java.util.Scanner;

public class MoE {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.print("Introduzca su nombre de concursante: ");
        String nombreJugador = sc.nextLine();

        System.out.print("Introduzca el saldo inicial con el que entra al concurso: ");
        double saldo = sc.nextDouble();

        while (saldo <= 0) {
            System.out.print("Cantidad no válida. El saldo inicial debe ser mayor que 0: ");
            saldo = sc.nextDouble();
        }

        int ronda = 1;
        boolean retirado = false;

        while (saldo > 0 && ronda <= 5 && !retirado) {
            mostrarEstado(nombreJugador, ronda, saldo);

            System.out.print("¿Quieres jugar esta ronda o retirarte? (Escribe JUGAR o SALIR): ");
            String decision = sc.next();

            if (decision.equalsIgnoreCase("SALIR")) {
                retirado = true;
            } else {
                System.out.printf("Saldo actual: " + saldo + " ¿Cuánto dinero quieres apostar?: ");
                double apuesta = sc.nextDouble();

                while (apuesta <= 0 || apuesta > saldo) {
                    System.out.printf("Apuesta no válida. Introduzca un valor positivo que no supere su saldo actual: ");
                    apuesta = sc.nextDouble();
                }

                System.out.println("\nElige la prueba de esta ronda:");
                System.out.println("  1. Boom (Desactiva la bomba adivinando el PIN de 3 cifras)");
                System.out.println("  2. Blackjack Express (Llega a 21 sin pasarte)");
                System.out.print("Opción: ");
                int opcionJuego = sc.nextInt();

                while (opcionJuego < 1 || opcionJuego > 2) {
                    System.out.print("Opción no válida. Elige una de las opciones disponibles -_-: ");
                    opcionJuego = sc.nextInt();
                }

                boolean rondaSuperada = false;

                switch (opcionJuego) {
                    case 1:
                        rondaSuperada = jugarBombaWordle(sc, r, 7);
                        break;
                    case 2:
                        rondaSuperada = jugarBlackjack(sc, r, 21);
                        break;
                }

                if (rondaSuperada) {
                    saldo = actualizarSaldo(saldo, apuesta, true);
                    System.out.printf("\n¡ENHORABUENA! Has ganado " + apuesta + " €. Nuevo saldo: \n" + saldo);

                    if (ronda == 5) {
                        System.out.println("¡HAS COMPLETADO LAS 5 PARTIDAS DEL CASINO!");
                    }
                } else {
                    saldo = actualizarSaldo(saldo, apuesta, false);
                    System.out.printf("\nHas perdido " + apuesta + " €. Saldo restante: \n" + saldo);

                    if (saldo <= 0) {
                        System.out.println("Te has quedado sin dinero. ¡BANCARROTA!");
                    }
                }

                ronda++;
            }
        }

        System.out.println("\n=======================================================");
        System.out.println("FIN DE LA PARTIDA PARA " + nombreJugador.toUpperCase());
        System.out.printf("Saldo final: " + saldo);
        System.out.println("\n=======================================================");

        sc.close();
    }

    public static void mostrarEstado(String jugador, int ronda, double saldo) {
        System.out.println("\n=======================================================");
        System.out.printf("  JUGADOR: " + jugador + " | PARTIDA: " + ronda);
        System.out.printf("  SALDO ACTUAL: " + saldo);
        System.out.println("\n=======================================================");
    }

    // =========================================================================
    // 1. Boom (Desactiva la bomba adivinando el PIN de 3 cifras)
    // =========================================================================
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
            System.out.print("Intento " + intento + ". -> Introduce PIN: ");
            int apuesta = sc.nextInt();

            if (apuesta < 100 || apuesta > 999) {
                System.out.println("PIN denegado. Debe estar entre 100 y 999. ¡Pierdes un intento!\n");
            } else {
                if (apuesta == pinSecreto) {
                    System.out.println("Pista:  " + numeroS1 + " [OK]  |  " + numeroS2 + " [OK]  |  " + numeroS3 + " [OK]");
                    System.out.println("¡BOMBA DESACTIVADA!");
                    return true;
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
        }

        System.out.println("¡BOOM! GAME OVER :(");
        System.out.println("El PIN secreto era: " + pinSecreto);
        return false;
    }

    // =========================================================================
    // 2. Blackjack Express (Llega a 21 sin pasarte)
    // =========================================================================
    public static boolean jugarBlackjack(Scanner sc, Random r, int limite) {
        System.out.println("\n#############################################################################");
        System.out.println("#                                                                           #");
        System.out.println("#   #####   #        ###    ####  #   #      #####    ###    ####  #   #    #");
        System.out.println("#   #    #  #       #   #  #      #  #           #   #   #  #      #  #     #");
        System.out.println("#   #####   #       #####  #      ###            #   #####  #      ###      #");
        System.out.println("#   #    #  #       #   #  #      #  #       #   #   #   #  #      #  #     #");
        System.out.println("#   #####   ######  #   #   ####  #   #       ###    #   #   ####  #   #    #");
        System.out.println("#                                                                           #");
        System.out.println("#############################################################################");
        System.out.println("Cartas del 1 al 11 (As = 11). Si sacas 10 y 11 de inicio, ¡BLACKJACK DIRECTO!\n");

        int carta1 = r.nextInt(1, 12);
        int carta2 = r.nextInt(1, 12);
        int puntosJugador = carta1 + carta2;

        System.out.println("Tus dos primeras cartas:");
        mostrarCarta(carta1);
        mostrarCarta(carta2);
        System.out.println("Total inicial: " + puntosJugador + "\n");

        if ((carta1 == 10 && carta2 == 11) || (carta1 == 11 && carta2 == 10)) {
            System.out.println("¡¡¡BLACKJACK!!! Ganas de golpe.");
            return true;
        }

        if (puntosJugador > limite) {
            puntosJugador -= 10;
            System.out.println("Tenías dos Ases; uno pasa a valer 1. Tu total ajustado es: " + puntosJugador);
        }

        int decisionBlack = 1;
        while (decisionBlack == 1 && puntosJugador < limite) {
            System.out.print("¿Qué haces? (1. Pedir carta / 2. Plantarse): ");
            decisionBlack = sc.nextInt();

            while (decisionBlack < 1 || decisionBlack > 2) {
                System.out.print("Opción no válida. Elige 1 (Pedir) o 2 (Plantarse): ");
                decisionBlack = sc.nextInt();
            }

            if (decisionBlack == 1) {
                int nuevaCarta = r.nextInt(1, 12);
                puntosJugador += nuevaCarta;
                System.out.println("-> Sacas un [" + nuevaCarta + "]:");
                mostrarCarta(nuevaCarta);
                System.out.println("Total: " + puntosJugador + "\n");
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

    // =========================================================================
    // 2. Métodos
    // =========================================================================
    public static void mostrarCarta(int valor) {
        String etiqueta = (valor == 11) ? "A" : ("" + valor);
        String espacio = (valor == 10) ? "" : " ";

        System.out.println("#########################");
        System.out.println("# " + etiqueta + espacio + "                    #");
        System.out.println("#                       #");
        System.out.println("#           #           #");
        System.out.println("#          ###          #");
        System.out.println("#         #####         #");
        System.out.println("#        #######        #");
        System.out.println("#       #########       #");
        System.out.println("#        #######        #");
        System.out.println("#           #           #");
        System.out.println("#          ###          #");
        System.out.println("#                       #");
        System.out.println("#                    " + espacio + etiqueta + " #");
        System.out.println("#########################");
    }

    public static double actualizarSaldo(double saldoActual, double apuesta, boolean haGanado) {
        if (haGanado) {
            return saldoActual + apuesta;
        } else {
            return saldoActual - apuesta;
        }
    }
}
