import java.math.BigDecimal;

public class Boleto extends FormaPagamento {
    
    private String numeroBoleto;
    
    public Boleto(String numeroBoleto) {
        this.numeroBoleto = numeroBoleto;
    }
    
    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        // Simulação de validação: número de boleto deve ter 47 ou 48 dígitos
        if (numeroBoleto == null || (numeroBoleto.length() != 47 && numeroBoleto.length() != 48)) {
            throw new PagamentoInvalidoException("Número de boleto inválido.");
        }
        System.out.println("Boleto validado com sucesso.");
    }
    
    @Override
    public void processarPagamento(BigDecimal valor) {
        System.out.println("Gerando boleto de R$" + String.format("%.2f", valor) + ". Numero: " + numeroBoleto);
        // Lógica de geração de boleto real aqui...
    }
}