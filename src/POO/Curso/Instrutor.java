package POO.Curso;

import java.math.BigDecimal;

public class Instrutor extends Usuario {
    private String especialidade;
    private BigDecimal valorPorHora;



    public Instrutor(int id, String nome, String email, String especialidade, BigDecimal valorPorHora) {
        super(id, nome, email);
        this.especialidade = especialidade;
        this.valorPorHora = valorPorHora;

    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public BigDecimal getValorPorHora() {
        return valorPorHora;
    }
    public void setValorPorHora(BigDecimal valorPorHora) {
        this.valorPorHora = valorPorHora;
    }
}