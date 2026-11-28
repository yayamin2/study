package AulasRocketSeat.Fundamentos.Operadores;

public class Unarios {
    public static void main(String[] args) {

        int numero = +5;
        System.out.println(numero);
        System.out.println(-numero);

        int y = 5;
        y--;
        System.out.println(y);

        int x = 5;
        System.out.println(x++);
        System.out.println(++x);
        System.out.println(x);

        int a = 10;
        int b = +a; // 10
        System.out.println(b);

        boolean ativo = true;
        boolean inativo = !ativo;
        System.out.println(inativo);

        int n = 5;
        int inv = ~n;
        System.out.println(inv);
    }
}
