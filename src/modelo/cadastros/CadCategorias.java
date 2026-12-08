import java.util.List;
import src.modelo.classes.Categoria;

public record CadCategorias(Categoria categoria, List<Categoria> categorias) {
    public CadCategorias {
        categorias = List.copyOf(categorias);
    }
}