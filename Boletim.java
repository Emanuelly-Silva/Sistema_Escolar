public class Boletim {
    private Aluno aluno;

    public Boletim(Aluno aluno) {
        this.aluno = aluno;
    }

    public void mostrarBoletim() {
        System.out.println("Boletim do aluno(a): " + aluno.getNome());
    }
}
