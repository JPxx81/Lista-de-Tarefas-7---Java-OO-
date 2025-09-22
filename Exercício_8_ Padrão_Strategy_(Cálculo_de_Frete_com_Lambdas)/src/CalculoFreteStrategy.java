import java.math.BigDecimal;

@FunctionalInterface
public interface CalculoFreteStrategy {
    BigDecimal calcular(BigDecimal valorTotal, String cep);
}