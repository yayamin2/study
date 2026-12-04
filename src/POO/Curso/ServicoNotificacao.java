package POO.Curso;

public class ServicoNotificacao {
    public void enviarNotificacao(Matricula matricula1) {
        System.out.println("Matrícula realizada com sucesso! " + " Nome do aluno: " + matricula1.getAluno().getNome() + " - " + " ID do curso: " + matricula1.getCurso().getId() + " - " + " Nome do curso: " + matricula1.getCurso().getNome());
    }
}
