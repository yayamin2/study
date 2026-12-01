package AulasRocketSeat.Fundamentos.Excecoes;

import java.util.Scanner;

public class cadastro {
    static void main(String[] args) {
// O try-with-resources garante que o Scanner será fechado automaticamente
        // ao final do bloco, mesmo se acontecer algum erro inesperado.
        try (Scanner sc = new Scanner(System.in)) {

            String nome = lerTextoNaoVazio(sc, "Digite seu nome: ");
            String sobrenome = lerTextoNaoVazio(sc, "Digite seu sobrenome: ");
            int idade = lerIdade(sc);
            double altura = lerAltura(sc);

            System.out.println("Olá, me chamo " + nome.toUpperCase() + " " + sobrenome
                    + ", tenho " + idade + " anos e minha altura é " + altura + " metros.");
        }
    }

    /**
     * Garante que o usuário digite um texto que não esteja vazio.
     */
    private static String lerTextoNaoVazio(Scanner sc, String prompt) {

        while (true) {
            System.out.print(prompt);

            String valor = sc.nextLine().trim();

            if (!valor.isEmpty()) {
                return valor;
            }

            System.out.println("Entrada inválida. Esse campo não pode ficar vazio.");
        }
    }

    private static int lerIdade(Scanner sc) {
        while (true) {
            System.out.print("Digite sua idade: ");

            String entrada = sc.nextLine().trim();

            try {
                // Tenta converter o texto para número inteiro.
                // Se o usuário digitar "abc" ou "25.5", o Java lança NumberFormatException.
                int idade = Integer.parseInt(entrada);

                if (idade >= 0 && idade <= 130) {
                    return idade; // Dado válido: encerra o método e retorna a idade.
                }

                System.out.println("Idade fora do intervalo esperado (0 a 130).");

            } catch (NumberFormatException e) {
                // Captura o erro caso Integer.parseInt() falhe.
                // Sem esse catch, o programa quebraria e encerraria abruptamente.
                System.out.println("Digite um número inteiro válido para a idade.");
            }
        }
    }

    /**
     * Lê a altura como texto, aceita tanto ponto quanto vírgula,
     * e converte para double com tratamento de erro.
     */
    private static double lerAltura(Scanner sc) {
        while (true) {
            System.out.print("Digite a sua altura (ex.: 1.65 ou 1,65): ");

            // replace(',', '.') troca vírgula por ponto antes da conversão.
            String entrada = sc.nextLine().trim().replace(',', '.');

            try {
                // Tenta converter o texto normalizado para número decimal.
                // Se o usuário digitar letras ou algo inválido, lança NumberFormatException.
                double altura = Double.parseDouble(entrada);

                if (altura > 0 && altura <= 3.0) {
                    return altura; // Dado válido: encerra o método e retorna a altura.
                }

                System.out.println("Altura inválida. Informe um valor maior que 0 e até 3.0 metros.");

            } catch (NumberFormatException e) {
                // Captura o erro de conversão sem deixar o programa travar.
                System.out.println("Digite um número decimal válido para a altura.");
            }
        }
    }
}