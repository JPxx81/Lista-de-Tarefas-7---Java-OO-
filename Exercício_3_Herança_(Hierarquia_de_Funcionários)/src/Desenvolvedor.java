import java.math.BigDecimal;

public class Desenvolvedor extends Funcionario {

    public Desenvolvedor(String nome, BigDecimal salario) {
        super(nome, salario);
    }

    @Override
    public BigDecimal calcularBonus() {
        // Bônus do desenvolvedor: 10% do salário
        return this.salario.multiply(new BigDecimal("0.10"));
    }
}