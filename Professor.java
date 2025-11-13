public class Professor {
    private String nome;
    private Curso curso; 

    public Professor(String nome) {
        this.nome = nome;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public void ministrarAula() {
        System.out.println("O Professor " + nome + " está dando aula no curso de " + curso.getNome());
    }

    public String getNome() {
        return nome;
    }
}
