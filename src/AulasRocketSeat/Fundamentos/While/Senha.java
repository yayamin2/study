package AulasRocketSeat.Fundamentos.While;

import java.util.Scanner;

public class Senha {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int senha = 123456;
        int senhaDigitada = 0;

        while (senhaDigitada != senha) {
            System.out.println("Digite a senha: ");
            senhaDigitada = sc.nextInt();
        }
        System.out.println("Acesso permitido!");
        sc.close();
    }
}
