import java.math.BigDecimal;

public class Pix extends FormaPagamento {
    
    private String chavePix;
    
    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }
    
    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        // Simulação de validação: a chave não pode ser nula ou vazia
        if (chavePix == null || chavePix.trim().isEmpty()) {
            throw new PagamentoInvalidoException("A chave Pix não pode ser nula ou vazia.");
        }
        System.out.println("Chave Pix validada com sucesso.");
    }
    
    @Override
    public void processarPagamento(BigDecimal valor) {
        System.out.println("Gerando QR Code Pix de R$" + String.format("%.2f", valor) + " para a chave: " + chavePix);
        // Lógica de processamento Pix real aqui...
    }
}