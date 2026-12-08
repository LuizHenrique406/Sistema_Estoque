import java.util.List;
import src.modelo.classes.Produto;

public record CadProdutos(Produto produto, List <Produto> produtos) {
    public CadProdutos {
        produtos = List.copyOf(produtos);
    }
    
}