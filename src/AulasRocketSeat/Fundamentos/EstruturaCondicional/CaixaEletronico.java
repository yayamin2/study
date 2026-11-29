package AulasRocketSeat.Fundamentos.EstruturaCondicional;

public class CaixaEletronico {
    static void main(String[] args) {

        double saldo = 25.0;
        double valorSolicitado = 50.0;

        if (valorSolicitado <= saldo) {
            saldo = saldo - valorSolicitado;
            System.out.println("Saque realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente para realizar o saque!");

        }
        System.out.println("Saldo atual: " + saldo);
    }
}