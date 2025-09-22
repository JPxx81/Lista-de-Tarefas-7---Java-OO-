import java.math.BigDecimal;

public class PacStrategy implements CalculoFreteStrategy {
    
    @Override
    public BigDecimal calcular(BigDecimal valorTotal, String cep) {
        if (!cep.matches("\\d{5}-\\d{3}")) {
            throw new CepInvalidoException("CEP em formato invalido para PAC.");
        }
        System.out.println("Calculando frete por PAC...");
        return new BigDecimal("15.00"); // Valor fixo simulado
    }
}