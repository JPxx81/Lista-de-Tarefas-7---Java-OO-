import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        // Criando uma lista de objetos do tipo IMeioTransporte
        List<IMeioTransporte> veiculos = new ArrayList<>();
        veiculos.add(new Carro());
        veiculos.add(new Bicicleta());
        veiculos.add(new Trem());

        System.out.println("--- Demonstrando o polimorfismo ---");
        
        // Iterando sobre a lista e chamando os métodos
        for (IMeioTransporte veiculo : veiculos) {
            System.out.println("\n----------------------------------");
            System.out.println("Operando " + veiculo.getClass().getSimpleName() + "...");
            
            try {
                veiculo.acelerar(20);
                veiculo.acelerar(10);
                veiculo.frear(5);
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        
        System.out.println("\n--- Demonstrando excecoes ---");
        Carro carroDeTeste = new Carro();
        
        try {
            System.out.println("\nTentando acelerar o carro alem do limite...");
            carroDeTeste.acelerar(150); // Acelera para 150
            carroDeTeste.acelerar(50);  // Tenta acelerar para 200, causando erro
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        try {
            System.out.println("\nTentando frear com valor negativo...");
            carroDeTeste.frear(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}