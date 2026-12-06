package POO.Enums;

public class EnumerarEstados {
    public static void main(String[] args) {
        EstadoBrasileiro estado = EstadoBrasileiro.valueOf("SAO_PAULO");
        System.out.println(estado.getNome());
        System.out.println(estado.getSigla());
    }
}
