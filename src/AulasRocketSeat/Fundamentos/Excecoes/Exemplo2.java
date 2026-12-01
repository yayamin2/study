package AulasRocketSeat.Fundamentos.Excecoes;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Exemplo2 {
    public static void main(String[] args) {
        System.out.println("=== TESTANDO EXCEÇÕES EM JAVA ===\n");

        testarNullPointer();
        testarArrayIndexOutOfBounds();
        testarArithmeticException();
        testarIllegalArgument();
        testarClassCast();
        testarFileNotFound();
        testarClassNotFound();
        testarExcecaoPersonalizada();
    }

    // 1. NullPointerException (Unchecked)
    private static void testarNullPointer() {
        try {
            String texto = null;
            System.out.println(texto.length());
        } catch (NullPointerException e) {
            System.out.println("[1] NullPointerException capturada: Tentativa de usar objeto nulo.");
        }
    }

    // 2. ArrayIndexOutOfBoundsException (Unchecked)
    private static void testarArrayIndexOutOfBounds() {
        try {
            int[] numeros = {10, 20, 30};
            System.out.println(numeros[5]); // Índice 5 não existe
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("[2] ArrayIndexOutOfBoundsException capturada: Índice fora do limite -> " + e.getMessage());
        }
    }

    // 3. ArithmeticException (Unchecked)
    private static void testarArithmeticException() {
        try {
            int divisao = 10 / 0;
            System.out.println(divisao);
        } catch (ArithmeticException e) {
            System.out.println("[3] ArithmeticException capturada: Erro matemático -> " + e.getMessage());
        }
    }

    // 4. IllegalArgumentException (Unchecked)
    private static void testarIllegalArgument() {
        try {
            definirIdade(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("[4] IllegalArgumentException capturada: " + e.getMessage());
        }
    }

    private static void definirIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa: " + idade);
        }
    }

    // 5. ClassCastException (Unchecked)
    private static void testarClassCast() {
        try {
            Object obj = "Sou uma String";
            Integer numero = (Integer) obj; // Conversão inválida
            System.out.println(numero);
        } catch (ClassCastException e) {
            System.out.println("[5] ClassCastException capturada: Conversão incompatível -> " + e.getMessage());
        }
    }

    // 6. FileNotFoundException / IOException (Checked)
    private static void testarFileNotFound() {
        // try-with-resources fecha o arquivo automaticamente se ele existir
        try (FileReader leitor = new FileReader("arquivo_que_nao_existe.txt")) {
            leitor.read();
        } catch (FileNotFoundException e) {
            System.out.println("[6] FileNotFoundException capturada: Arquivo não encontrado.");
        } catch (IOException e) {
            System.out.println("[6] IOException capturada: Erro de leitura.");
        }
    }

    // 7. ClassNotFoundException (Checked)
    private static void testarClassNotFound() {
        try {
            Class.forName("com.empresa.ClasseInexistente");
        } catch (ClassNotFoundException e) {
            System.out.println("[7] ClassNotFoundException capturada: Classe não encontrada -> " + e.getMessage());
        }
    }

    // 8. Exceção Personalizada (Regra de Negócio)
    private static void testarExcecaoPersonalizada() {
        try {
            sacar(100.0, 250.0);
        } catch (SaldoInsuficienteException e) {
            System.out.println("[8] Exceção Personalizada capturada: " + e.getMessage());
        }
    }

    private static void sacar(double saldo, double valorSaque) throws SaldoInsuficienteException {
        if (valorSaque > saldo) {
            throw new SaldoInsuficienteException("Saldo atual (R$ " + saldo + ") insuficiente para saque de R$ " + valorSaque);
        }
    }
}

// Classe da exceção personalizada (pode ficar no mesmo arquivo para facilitar o estudo)
class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
