import java.math.BigDecimal;

public abstract class FormaPagamento {
    
    // Método abstrato para validar os dados da forma de pagamento
    public abstract void validarPagamento() throws PagamentoInvalidoException;
    
    // Método abstrato para processar o pagamento com um valor específico
    public abstract void processarPagamento(BigDecimal valor);
}