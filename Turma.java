import java.util.List;

public class Turma {
    private String nome;
    private List<Aluno> alunos;

    public Turma(String nome, List<Aluno> alunos) {
        this.nome = nome;
        this.alunos = alunos;
    }

    public void listarAlunos() {
        System.out.println("Turma " + nome + " contém os seguintes alunos:");
        for (Aluno a : alunos) {
            System.out.println("- " + a.getNome());
        }
    }
}
