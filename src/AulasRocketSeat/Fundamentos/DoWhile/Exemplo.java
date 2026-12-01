package AulasRocketSeat.Fundamentos.DoWhile;

import java.util.Random;

public class Exemplo {
    static void main(String[] args) {

        do {
            System.out.println("Trim trim...");
        } while (tocando());
    }

    private static boolean tocando() {
        boolean atendeu = new Random().nextInt(3) == 1;
        System.out.println("Atendeu? " + atendeu);
        return !atendeu;
    }
}

