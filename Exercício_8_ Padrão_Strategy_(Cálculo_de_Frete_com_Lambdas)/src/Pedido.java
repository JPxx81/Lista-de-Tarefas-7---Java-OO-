import java.math.BigDecimal;

public class Pedido {

    private BigDecimal valorTotal;
    private String cep;

    public Pedido(BigDecimal valorTotal, String cep) {
        this.valorTotal = valorTotal;
        this.cep = cep;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public String getCep() {
        return cep;
    }
}