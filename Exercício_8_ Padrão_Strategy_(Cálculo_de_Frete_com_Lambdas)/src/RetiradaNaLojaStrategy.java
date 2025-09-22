import java.math.BigDecimal;

public class RetiradaNaLojaStrategy implements CalculoFreteStrategy {

    @Override
    public BigDecimal calcular(BigDecimal valorTotal, String cep) {
        System.out.println("Calculando frete para Retirada na Loja...");
        return BigDecimal.ZERO;
    }
}