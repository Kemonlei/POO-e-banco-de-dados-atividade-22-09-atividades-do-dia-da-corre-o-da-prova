public class Biblioteca {
    private Livro[] livros;
    private int contador;

    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        contador = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (contador < livros.length) {
            livros[contador] = livro;
            contador++;
            System.out.println("Livro adicionado: " + livro.getTitulo());
        } else {
            System.out.println("Não há espaço para mais livros.");
        }
    }

    public void emprestarLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].emprestar();
                return;
            }
        }
        System.out.println("Livro não encontrado: " + titulo);
    }

    public void devolverLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].devolver();
                return;
            }
        }
        System.out.println("Livro não encontrado: " + titulo);
    }

    public void mostrarLivros() {
        System.out.println("Livros na biblioteca:");
        for (int i = 0; i < contador; i++) {
            System.out.println("Título: " + livros[i].getTitulo() + " | Autor: " + livros[i].autor + " | Disponível: " + (livros[i].isDisponivel() ? "Sim" : "Não"));
        }
    }
}
