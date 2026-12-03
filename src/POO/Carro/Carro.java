package POO.Carro;

public class Carro {

    //atributos (características)
    String cor;
    String modelo;
    int ano;
    double velocidadeAtual;

    //método para acelerar (ações)
    public void acelerar(double quantidade) {
        velocidadeAtual += quantidade;
        System.out.println(modelo + " acelerou! Velocidade atual: " + velocidadeAtual + " km/h");
    }
    //método para frear
    public void frear(double quantidade) {
        velocidadeAtual -= quantidade;
        if (velocidadeAtual < 0) velocidadeAtual=0;
        System.out.println(modelo + " freou! Velocidade atual: " + velocidadeAtual + " km/h");
    }
    //método para exibir informações do carro
    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Cor: " + cor);
        System.out.println("Ano: " + ano);
        System.out.println("Velocidade atual: " + velocidadeAtual + " km/h");
    }
}
