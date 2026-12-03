package condicionais;

import java.util.Scanner;

public class Banco {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo=2000.00;
        double valorSaque;

        System.out.println("Digite o valor do saque: ");
        valorSaque = sc.nextDouble();

        if (valorSaque <= saldo) {
            System.out.println("Saque realizado com sucesso, seu saldo atual é: " + (saldo - valorSaque));
        } else {
            System.out.println("Saldo insuficiente para realizar o saque, seu saldo atual é: " + saldo);
        }
    }
}


