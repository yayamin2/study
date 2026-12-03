package POO.Carro;

public class Main {
    static void main(String[] args) {

        //objeto carro1 é uma instância da classe Carro
        Carro carro1 = new Carro();
        carro1.modelo = "Civic";
        carro1.cor = "Prata";
        carro1.ano = 2020;

        //objeto carro2 é uma instância da classe Carro
        Carro carro2 = new Carro();
        carro2.modelo = "Corolla";
        carro2.cor = "Preto";
        carro2.ano = 2021;

        //metodos carro1
        carro1.acelerar(50);
        carro1.frear(20);
        carro1.exibirInformacoes();

        System.out.println("-----------------------------");

        //metodos carro2
        carro2.acelerar(60);
        carro2.frear(30);
        carro2.exibirInformacoes();

    }
}
