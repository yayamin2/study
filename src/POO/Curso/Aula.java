package POO.Curso;

public class Aula {
    private int id;
    private String titulo;
    private int duracaoMinutos;

    public Aula(int id, String titulo, int duracao) {
        this.id = id;
        this.titulo = titulo;
        this.duracaoMinutos = duracao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracao() {
        return duracaoMinutos;
    }

    public void setDuracao(int duracao) {
        this.duracaoMinutos = duracao;
    }

    public void exibirInformacoes() {
        System.out.println("Aula ID: " + id);
        System.out.println("Título: " + titulo);
        System.out.println("Duração: " + duracaoMinutos + " minutos");
    }
}
