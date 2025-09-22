import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Criando uma lista de Funcionario para demonstrar polimorfismo
        List<Funcionario> funcionarios = new ArrayList<>();

        // Adicionando instâncias das classes filhas à lista
        funcionarios.add(new Gerente("Joao", new BigDecimal("10000.00")));
        funcionarios.add(new Desenvolvedor("Maria", new BigDecimal("5000.00")));
        funcionarios.add(new Gerente("Pedro", new BigDecimal("12000.00")));

        // Iterando sobre a lista e calculando o bônus de cada um
        System.out.println("--- Calculo de Bonus dos Funcionarios ---");
        for (Funcionario f : funcionarios) {
            System.out.println("----------------------------------------");
            System.out.println("Funcionario: " + f.getNome());
            System.out.println("Salario: R$" + String.format("%.2f", f.getSalario()));
            // O Java sabe qual método calcularBonus() chamar
            System.out.println("Bonus: R$" + String.format("%.2f", f.calcularBonus()));
        }

        // Tentando criar um funcionário com salário inválido
        System.out.println("\n--- Tentando criar funcionario com salario negativo ---");
        try {
            new Desenvolvedor("Carlos", new BigDecimal("-1000.00"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}