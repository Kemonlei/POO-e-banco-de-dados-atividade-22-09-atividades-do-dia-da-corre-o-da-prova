public class Main {
    public static void main(String[] args) {
        // Instanciando dois objetos da classe Livraria
        Livraria livraria1 = new Livraria("Livraria Central", "Rua das Flores, 123", 100);
        Livraria livraria2 = new Livraria("Livraria do Bairro", "Av. Brasil, 456", 50);

        // Alterando atributos
        livraria1.setQuantidadeLivros(120);
        livraria2.setEndereco("Av. Amazonas, 789");

        // Imprimindo atributos
        System.out.println("Dados da Livraria 1:");
        livraria1.mostrarDados();
        System.out.println();
        System.out.println("Dados da Livraria 2:");
        livraria2.mostrarDados();
        System.out.println();

        // Invocando métodos
        livraria1.adicionarLivros(30);
        livraria2.venderLivros(10);
        System.out.println();
        System.out.println("Dados atualizados da Livraria 1:");
        livraria1.mostrarDados();
        System.out.println("Dados atualizados da Livraria 2:");
        livraria2.mostrarDados();
    }
}
