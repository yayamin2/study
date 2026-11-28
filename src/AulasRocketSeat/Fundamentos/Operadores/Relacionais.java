package AulasRocketSeat.Fundamentos.Operadores;

public class Relacionais {
    static void main(String[] args) {
        int a = 10;
        int b = 20;

        int idadeYasmin = 20;
        boolean isYasminMaiorDeIdade = idadeYasmin >= 18;

        if (isYasminMaiorDeIdade) {
            System.out.println("Yasmin é maior de idade");
        }

        if (a > b) {
            System.out.println("A é maior que B");

            if (a < b) {
                System.out.println("A é menor que B");
            }

            if ( a >= b) {
                System.out.println("A é maior ou igual a B");
            }

            if (a <= b) {
                System.out.println("A é menor ou igual a B");
            }
        }
    }
}
