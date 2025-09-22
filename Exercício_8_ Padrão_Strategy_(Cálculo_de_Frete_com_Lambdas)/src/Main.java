import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Pedido pedido = new Pedido(new BigDecimal("250.00"), "12345-678");
        CalculadoraFrete calculadora = new CalculadoraFrete(new SedexStrategy());

        // 1. Usando a estratégia Sedex
        System.out.println("--- Usando estrategia Sedex ---");
        BigDecimal freteSedex = calculadora.calcular(pedido);
        System.out.println("Frete Sedex: R$" + freteSedex);

        // 2. Trocando para a estratégia PAC
        System.out.println("\n--- Trocando para estrategia PAC ---");
        calculadora.setFreteStrategy(new PacStrategy());
        BigDecimal fretePac = calculadora.calcular(pedido);
        System.out.println("Frete PAC: R$" + fretePac);

        // 3. Trocando para a estratégia Retirada na Loja
        System.out.println("\n--- Trocando para estrategia Retirada na Loja ---");
        calculadora.setFreteStrategy(new RetiradaNaLojaStrategy());
        BigDecimal freteRetirada = calculadora.calcular(pedido);
        System.out.println("Frete Retirada na Loja: R$" + freteRetirada);

        // 4. Usando uma lambda como estratégia promocional
        System.out.println("\n--- Aplicando estrategia via lambda ---");
        // Frete grátis para pedidos acima de R$ 200,00
        CalculoFreteStrategy freteGratisPromocional = (valorTotal, cep) -> {
            System.out.println("Aplicando frete promocional...");
            if (valorTotal.compareTo(new BigDecimal("200.00")) > 0) {
                return BigDecimal.ZERO;
            } else {
                // Caso contrário, usa uma regra padrão, por exemplo, o frete PAC
                return new BigDecimal("15.00");
            }
        };

        calculadora.setFreteStrategy(freteGratisPromocional);
        BigDecimal fretePromocional = calculadora.calcular(pedido);
        System.out.println("Frete Promocional: R$" + fretePromocional);

        // 5. Demonstração de exceção para CEP inválido
        System.out.println("\n--- Demonstracao de erro de validacao ---");
        Pedido pedidoInvalido = new Pedido(new BigDecimal("50.00"), "cep-invalido");
        try {
            calculadora.setFreteStrategy(new SedexStrategy());
            calculadora.calcular(pedidoInvalido);
        } catch (CepInvalidoException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}