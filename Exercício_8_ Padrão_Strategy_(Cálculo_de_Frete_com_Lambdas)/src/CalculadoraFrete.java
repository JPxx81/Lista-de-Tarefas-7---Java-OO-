import java.math.BigDecimal;

public class CalculadoraFrete {

    private CalculoFreteStrategy freteStrategy;

    public CalculadoraFrete(CalculoFreteStrategy freteStrategy) {
        this.freteStrategy = freteStrategy;
    }

    public void setFreteStrategy(CalculoFreteStrategy freteStrategy) {
        this.freteStrategy = freteStrategy;
    }

    public BigDecimal calcular(Pedido pedido) {
        return freteStrategy.calcular(pedido.getValorTotal(), pedido.getCep());
    }
}