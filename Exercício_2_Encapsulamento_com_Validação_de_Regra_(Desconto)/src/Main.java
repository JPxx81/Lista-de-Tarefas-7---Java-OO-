
import DescontoInvalidoException.DescontoInvalidoException;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Demonstrando o metodo aplicarDesconto ---");

        // Criando uma instância de Produto
        Produto produto2 = new Produto("Livro", 100.0, 10);
        System.out.println("Produto: " + produto2.getNome());
        System.out.println("Preco original: R$" + String.format("%.2f", produto2.getPreco()));

        // Aplicando um desconto válido
        try {
            System.out.println("\nTentando aplicar 20% de desconto...");
            produto2.aplicarDesconto(20);
            System.out.println("Desconto aplicado com sucesso!");
            System.out.println("Novo preco: R$" + String.format("%.2f", produto2.getPreco()));
        } catch (DescontoInvalidoException e) {
            System.out.println("Erro ao aplicar desconto: " + e.getMessage());
        }

        // Tentando aplicar um desconto inválido (maior que 50%)
        try {
            System.out.println("\nTentando aplicar 60% de desconto...");
            produto2.aplicarDesconto(60);
        } catch (DescontoInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        
        // Tentando aplicar um desconto inválido (negativo)
        try {
            System.out.println("\nTentando aplicar -10% de desconto...");
            produto2.aplicarDesconto(-10);
        } catch (DescontoInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}