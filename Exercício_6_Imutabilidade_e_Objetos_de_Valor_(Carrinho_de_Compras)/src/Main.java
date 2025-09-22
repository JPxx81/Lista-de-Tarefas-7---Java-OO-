import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- Criando produtos ---");
        Produto p1 = new Produto("Laptop", new Dinheiro(new BigDecimal("3500.00"), Moeda.BRL));
        Produto p2 = new Produto("Mouse", new Dinheiro(new BigDecimal("80.50"), Moeda.BRL));

        // 1. Criação do carrinho inicial (vazio)
        System.out.println("\n--- Carrinho Inicial ---");
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        System.out.println("Total: " + carrinho.getTotal());

        // 2. Adiciona o primeiro item e cria um NOVO carrinho
        System.out.println("\n--- Adicionando Laptop ---");
        CarrinhoDeCompras carrinhoComLaptop = carrinho.adicionarItem(p1, 1);
        System.out.println("Subtotal: " + carrinhoComLaptop.getSubtotal());
        
        // 3. Adiciona o segundo item e cria um NOVO carrinho
        System.out.println("\n--- Adicionando Mouse ---");
        CarrinhoDeCompras carrinhoCompleto = carrinhoComLaptop.adicionarItem(p2, 2);
        System.out.println("Subtotal: " + carrinhoCompleto.getSubtotal());
        
        // 4. Aplica um cupom de desconto e cria um NOVO carrinho
        System.out.println("\n--- Aplicando cupom de 10% ---");
        CarrinhoDeCompras carrinhoComDesconto = carrinhoCompleto.aplicarCupom(new BigDecimal("0.10"));
        System.out.println("Subtotal: " + carrinhoComDesconto.getSubtotal());
        System.out.println("Total com desconto: " + carrinhoComDesconto.getTotal());
        
        // 5. O carrinho original e os intermediários continuam inalterados
        System.out.println("\n--- Verificando a imutabilidade ---");
        System.out.println("Carrinho original (Total): " + carrinho.getTotal());
        System.out.println("Carrinho com Laptop (Total): " + carrinhoComLaptop.getTotal());
        
        // 6. Demonstração de operações inválidas
        System.out.println("\n--- Demonstracao de Excecoes ---");
        try {
            new ItemCarrinho(p1, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado (quantidade): " + e.getMessage());
        }
        
        try {
            carrinho.aplicarCupom(new BigDecimal("0.50"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado (cupom): " + e.getMessage());
        }
    }
}