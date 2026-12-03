package condicionais;

import java.util.Scanner;

public class Senha {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a senha: ");
        String senha = sc.nextLine();

        boolean temNumero = false;

        for (int i = 0; i < senha.length(); i++) {
            char caractere = senha.charAt(i);

            if (caractere >= '0' && caractere <= '9') {
                temNumero = true;

            }
        }
    }
}
