package POO.Curso;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao sistema de gerenciamento de cursos!");
        Instrutor instrutor1 = new Instrutor(155, "Pedro", "pedro@email.com", "Java", new BigDecimal("2000.00"));
        Curso curso1 = new Curso(10, "Curso de Java", "Descrição do curso de Java", 80, instrutor1);
        Aluno aluno1 = new Aluno(1, "João", "joao@email.com", "um", (LocalDate.of(2000, 5, 28)));
        Matricula matricula1 = new Matricula(1, LocalDate.now(), "Ativa", aluno1, curso1);
        ServicoNotificacao servicoNotificacao = new ServicoNotificacao();
        servicoNotificacao.enviarNotificacao(matricula1);

        System.out.println("Instrutor: " + curso1.getInstrutor().getNome());
        System.out.println("Especialidade: " + curso1.getInstrutor().getEspecialidade());
        System.out.println("Valor por hora: " + curso1.getInstrutor().getValorPorHora());
    }
}
