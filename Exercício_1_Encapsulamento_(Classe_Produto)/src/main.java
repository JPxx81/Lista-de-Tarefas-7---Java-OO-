public class Main {
    public static void main(String[] args) {

        System.out.println("--- Criando um produto valido ---");
        try {
            Produto produto1 = new Produto("Cafe", 15.50, 50);
            System.out.println("Produto criado: " + produto1.getNome());
            System.out.println("Preco: R$" + produto1.getPreco());
            System.out.println("Estoque: " + produto1.getQuantidadeEmEstoque() + " unidades");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar produto: " + e.getMessage());
        }

        System.out.println("\n--- Tentando atribuir valores invalidos ---");

        // 1. Tentando criar um produto com nome nulo
        try {
            Produto produtoInvalidoNome = new Produto(null, 10.0, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // 2. Tentando criar um produto com preco negativo
        try {
            Produto produtoInvalidoPreco = new Produto("Refrigerante", -5.0, 30);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // 3. Tentando criar um produto com estoque negativo
        try {
            Produto produtoInvalidoEstoque = new Produto("Biscoito", 3.0, -10);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}