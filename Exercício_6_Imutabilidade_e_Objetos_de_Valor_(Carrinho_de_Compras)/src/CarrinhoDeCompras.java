import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CarrinhoDeCompras {

    private final List<ItemCarrinho> itens;
    private final BigDecimal descontoCupons;
    private static final BigDecimal MAX_CUPOM = new BigDecimal("0.30"); // 30%

    public CarrinhoDeCompras() {
        this.itens = Collections.emptyList();
        this.descontoCupons = BigDecimal.ZERO;
    }

    private CarrinhoDeCompras(List<ItemCarrinho> itens, BigDecimal descontoCupons) {
        this.itens = List.copyOf(itens); // Garante a imutabilidade da lista
        this.descontoCupons = descontoCupons.setScale(2, RoundingMode.HALF_EVEN);
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public Dinheiro getSubtotal() {
        if (itens.isEmpty()) {
            return new Dinheiro(BigDecimal.ZERO, Moeda.BRL);
        }
        Dinheiro total = new Dinheiro(BigDecimal.ZERO, itens.get(0).getProduto().getPreco().getMoeda());
        for (ItemCarrinho item : itens) {
            total = total.adicionar(item.getSubtotal());
        }
        return total;
    }

    public Dinheiro getTotal() {
        Dinheiro subtotal = getSubtotal();
        Dinheiro valorDoCupom = subtotal.aplicarPorcentagem(descontoCupons.doubleValue() * 100);
        return subtotal.subtrair(valorDoCupom);
    }
    
    public CarrinhoDeCompras adicionarItem(Produto produto, int quantidade) {
        List<ItemCarrinho> novaLista = new ArrayList<>(this.itens);
        novaLista.add(new ItemCarrinho(produto, quantidade));
        return new CarrinhoDeCompras(novaLista, this.descontoCupons);
    }

    public CarrinhoDeCompras removerItem(Produto produto) {
        List<ItemCarrinho> novaLista = new ArrayList<>(this.itens);
        novaLista.removeIf(item -> item.getProduto().equals(produto));
        return new CarrinhoDeCompras(novaLista, this.descontoCupons);
    }
    
    public CarrinhoDeCompras aplicarCupom(BigDecimal porcentagem) {
        if (porcentagem.compareTo(BigDecimal.ZERO) < 0 || porcentagem.compareTo(MAX_CUPOM) > 0) {
            throw new IllegalArgumentException("A porcentagem de cupom deve estar entre 0% e 30%.");
        }
        return new CarrinhoDeCompras(this.itens, porcentagem);
    }
}