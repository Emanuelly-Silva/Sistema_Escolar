public class Prova implements IAvaliacao {
    private double nota;

    public Prova(double nota) {
        this.nota = nota;
    }

    @Override
    public void avaliar() {
        System.out.println("Nota obtida na prova: " + nota);
    }
}
