import java.math.BigDecimal;

public class SedexStrategy implements CalculoFreteStrategy {
    
    @Override
    public BigDecimal calcular(BigDecimal valorTotal, String cep) {
        if (!cep.matches("\\d{5}-\\d{3}")) { // Exemplo de validação de CEP
            throw new CepInvalidoException("CEP em formato invalido para Sedex.");
        }
        System.out.println("Calculando frete por Sedex...");
        return new BigDecimal("25.50"); // Valor fixo simulado
    }
}