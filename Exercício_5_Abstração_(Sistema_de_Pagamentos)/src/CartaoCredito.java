import java.math.BigDecimal;

public class CartaoCredito extends FormaPagamento {
    
    private String numeroCartao;
    private String nomeTitular;
    
    public CartaoCredito(String numeroCartao, String nomeTitular) {
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
    }
    
    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        // Simulação de validação: número de cartão deve ter 16 dígitos
        if (numeroCartao == null || !numeroCartao.matches("\\d{16}")) {
            throw new PagamentoInvalidoException("Número de cartão inválido.");
        }
        System.out.println("Cartao de credito validado com sucesso.");
    }

    @Override
    public void processarPagamento(BigDecimal valor) {
        System.out.println("Processando pagamento de R$" + String.format("%.2f", valor) + " com cartao de credito.");
        // Lógica de processamento real aqui...
    }
}