package POO.Curso;

import java.time.LocalDate;

public class Aluno extends Usuario {
    private String nivelConhecimento;
    private LocalDate dataNascimento;

    public Aluno(int id, String nome, String email, String nivelConhecimento, LocalDate dataNascimento) {
        super(id, nome, email);
        this.nivelConhecimento = nivelConhecimento;
        this.dataNascimento = dataNascimento;
    }

    public String getNivelConhecimento() {
        return nivelConhecimento;
    }

    public void setNivelConhecimento(String nivelConhecimento) {
        this.nivelConhecimento = nivelConhecimento;
    }


    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}
