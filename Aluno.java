public class Aluno {
    private String nome;
    private int matricula;
    private double notaAv1;
    private double notaAv2;

    public Aluno(String nome, int matricula, double notaAv1, double notaAv2) {
        this.nome = nome;
        this.matricula = matricula;
        this.notaAv1 = notaAv1;
        this.notaAv2 = notaAv2;
    }

    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota Av1: " + notaAv1);
        System.out.println("Nota Av2: " + notaAv2);
    }

    public double calcularMedia() {
        return (notaAv1 + notaAv2) / 2.0;
    }

    public void verificarAprovacao() {
        double media = calcularMedia();
        System.out.println("Média: " + media);
        if (media >= 7.0) {
            System.out.println("Aluno aprovado!");
        } else {
            System.out.println("Aluno reprovado.");
        }
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getMatricula() { return matricula; }
    public void setMatricula(int matricula) { this.matricula = matricula; }
    public double getNotaAv1() { return notaAv1; }
    public void setNotaAv1(double notaAv1) { this.notaAv1 = notaAv1; }
    public double getNotaAv2() { return notaAv2; }
    public void setNotaAv2(double notaAv2) { this.notaAv2 = notaAv2; }
}
