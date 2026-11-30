package AulasRocketSeat.Fundamentos.For;

public class Nomes {
    static void main(String[] args) {
        String nomes[] = {"Yasmin", "João", "Maria", "Pedro"};
        for (int x= 0; x<nomes.length; x++){
            System.out.println("O nome no indice " + x + " é: " + nomes[x]);
        }
    }
}
