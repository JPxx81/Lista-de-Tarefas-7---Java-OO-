import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        // Criando um repositório para a entidade Produto (ID tipo Long)
        IRepository<Produto, Long> produtoRepository = new InMemoryRepository<>();

        // Salvando produtos
        System.out.println("--- Salvando produtos ---");
        produtoRepository.salvar(new Produto(1L, "Mouse Gamer"));
        produtoRepository.salvar(new Produto(2L, "Teclado Mecanico"));
        produtoRepository.salvar(new Produto(3L, "Monitor Ultrawide"));

        // Listando todos os produtos
        System.out.println("\n--- Lista de Produtos ---");
        List<Produto> produtos = produtoRepository.listarTodos();
        produtos.forEach(p -> System.out.println("Produto ID: " + p.getId() + ", Nome: " + p.getNome()));

        // Buscando um produto por ID
        System.out.println("\n--- Buscando produto com ID 2 ---");
        Optional<Produto> produtoEncontrado = produtoRepository.buscarPorId(2L);
        produtoEncontrado.ifPresent(p -> System.out.println("Encontrado: " + p.getNome()));

        // Removendo um produto
        System.out.println("\n--- Removendo produto com ID 1 ---");
        try {
            produtoRepository.remover(1L);
            System.out.println("Produto removido com sucesso.");
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Tentando remover um produto que não existe
        System.out.println("\n--- Tentando remover ID inexistente ---");
        try {
            produtoRepository.remover(99L);
        } catch (EntidadeNaoEncontradaException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // =========================================================================
        
        System.out.println("\n\n--- Demonstracao com a entidade Funcionario ---");
        // Criando um repositório para a entidade Funcionario (ID tipo String)
        IRepository<Funcionario, String> funcionarioRepository = new InMemoryRepository<>();

        // Salvando funcionários
        funcionarioRepository.salvar(new Funcionario("f001", "Ana Costa"));
        funcionarioRepository.salvar(new Funcionario("f002", "Bruno Silva"));

        // Listando todos os funcionários
        System.out.println("\n--- Lista de Funcionarios ---");
        List<Funcionario> funcionarios = funcionarioRepository.listarTodos();
        funcionarios.forEach(f -> System.out.println("Funcionario ID: " + f.getId() + ", Nome: " + f.getNome()));
    }
}