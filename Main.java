import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Curso cursoJava = new Curso("Programação Orientada a Objetos");
        Professor profCarlos = new Professor("Jonn");
        profCarlos.setCurso(cursoJava);
        profCarlos.ministrarAula();

        Aluno a1 = new Aluno("Alice");
        Aluno a2 = new Aluno("Pedro");
        List<Aluno> alunos = new ArrayList<>();
        alunos.add(a1);
        alunos.add(a2);

        Turma turmaA = new Turma("A", alunos);
        turmaA.listarAlunos();

        a1.getBoletim().mostrarBoletim();

        IAvaliacao prova = new Prova(8.5);
        IAvaliacao trabalho = new Trabalho(9.0);

        prova.avaliar();
        trabalho.avaliar();
    }
}
