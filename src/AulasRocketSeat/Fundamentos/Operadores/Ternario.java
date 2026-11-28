package AulasRocketSeat.Fundamentos.Operadores;

public class Ternario {
    static void main(String[] args) {
      String nome = "Yasmin";
      int idade = 20;
      final int MAIOR_IDADE  = 18;
      boolean maiorDeIdade = idade >= MAIOR_IDADE;
      String resultado = maiorDeIdade ? "Yasmin é maior de idade" : "Yasmin não é maior de idade";
      System.out.println(resultado);
    }
}
