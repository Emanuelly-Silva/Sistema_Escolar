public class Trabalho implements IAvaliacao {
    private double nota;

    public Trabalho(double nota) {
        this.nota = nota;
    }

    @Override
    public void avaliar() {
        System.out.println("Nota obtida no trabalho: " + nota);
    }
}
