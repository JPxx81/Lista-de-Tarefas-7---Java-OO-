import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        // Criando uma lista para demonstrar o polimorfismo
        List<FormaPagamento> pagamentos = new ArrayList<>();
        
        pagamentos.add(new CartaoCredito("1234567890123456", "Joao da Silva"));
        pagamentos.add(new Boleto("1234567890123456789012345678901234567890123456"));
        pagamentos.add(new Pix("joao.silva@email.com"));
        
        BigDecimal valorCompra = new BigDecimal("150.75");
        
        System.out.println("--- Processando Pagamentos ---");
        for (FormaPagamento forma : pagamentos) {
            System.out.println("\n----------------------------------------");
            System.out.println("Tipo: " + forma.getClass().getSimpleName());
            try {
                forma.validarPagamento();
                forma.processarPagamento(valorCompra);
            } catch (PagamentoInvalidoException e) {
                System.out.println("Erro na validação: " + e.getMessage());
            }
        }
        
        System.out.println("\n--- Demonstracao de Erros de Validacao ---");
        
        // Tentando criar formas de pagamento inválidas
        FormaPagamento cartaoInvalido = new CartaoCredito("123", "Joao da Silva");
        try {
            cartaoInvalido.validarPagamento();
        } catch (PagamentoInvalidoException e) {
            System.out.println("Erro esperado para cartao de credito: " + e.getMessage());
        }
        
        FormaPagamento boletoInvalido = new Boleto("12345");
        try {
            boletoInvalido.validarPagamento();
        } catch (PagamentoInvalidoException e) {
            System.out.println("Erro esperado para boleto: " + e.getMessage());
        }
    }
}