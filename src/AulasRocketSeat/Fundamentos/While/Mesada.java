package AulasRocketSeat.Fundamentos.While;

import java.util.concurrent.ThreadLocalRandom;

public class Mesada {
    public static void main(String[] args) {
        double mesada = 50.0;

        while (mesada > 0) {
            double valorDoce = valorAleatorio();

            if (valorDoce > mesada) {
                valorDoce = mesada;
            }

            System.out.println("Valor do doce: " + valorDoce + " adicionado ao carrinho");
            mesada = mesada - valorDoce;
        }

        System.out.println("Mesada encerrada. Saldo restante: " + mesada);
    }

    private static double valorAleatorio() {
        return ThreadLocalRandom.current().nextDouble(2, 8);
    }
}