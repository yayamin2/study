package AulasRocketSeat.Fundamentos.Excecoes;

public class Exemplo {
    public static void main(String[] args) {
        try {
            Number valor = Double.valueOf("a1.75");
            System.out.println(valor);
        } catch (NumberFormatException e) {
            System.err.println("Numero inválido, digite um número válido.");
        }
    }
}
