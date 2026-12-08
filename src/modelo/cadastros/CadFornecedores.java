import java.util.List;
import src.modelo.classes.Fornecedor;

public record CadFornecedores(Fornecedor fornecedor, List <Fornecedor> fornecedores) {
    public CadFornecedores {
        fornecedores = List.copyOf(fornecedores);
    }
}