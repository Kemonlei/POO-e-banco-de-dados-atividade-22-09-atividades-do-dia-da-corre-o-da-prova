public class Livraria {
    // Atributos
    private String nome;
    private String endereco;
    private int quantidadeLivros;

    // Construtor
    public Livraria(String nome, String endereco, int quantidadeLivros) {
        this.nome = nome;
        this.endereco = endereco;
        this.quantidadeLivros = quantidadeLivros;
    }

    // Métodos
    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Endereço: " + endereco);
        System.out.println("Quantidade de Livros: " + quantidadeLivros);
    }

    public void adicionarLivros(int quantidade) {
        quantidadeLivros += quantidade;
        System.out.println(quantidade + " livros adicionados.");
    }

    public void venderLivros(int quantidade) {
        if (quantidadeLivros >= quantidade) {
            quantidadeLivros -= quantidade;
            System.out.println(quantidade + " livros vendidos.");
        } else {
            System.out.println("Não há livros suficientes para vender.");
        }
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getQuantidadeLivros() {
        return quantidadeLivros;
    }

    public void setQuantidadeLivros(int quantidadeLivros) {
        this.quantidadeLivros = quantidadeLivros;
    }
}
