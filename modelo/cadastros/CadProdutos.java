import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
public class CadProdutos {
    private List<CadProdutos> produtos;
    private String nome;
    private double preco;
    private CadCategorias categoria;
    public CadProdutos() {
        this.produtos = new List<>();
    }
    public void AdcionarAcaoes(CadCategorias categoria){
        System.out.println("Digite um nome para o produto:");
        this.nome = sc.nextLine;
        System.out.println("Digite um preço para o produto:");
        this.preco = sc.nextDoule();
        this.categoria = categoria;
        CadProdutos lista = new CadProdutos(this.nome, this.preco, this.categoria);
        this.produtos.add(lista);
    }
    public void setNome() {
        System.out.println("Digite um novo nome para o produto:");
        this.nome = sc.nextLine();
    }
    public void setPreco() {
        System.out.println("Digite um novo prço para o produto:");
        this.preco = sc.nextDoule();
    }
    public void setCategoria(CadCategorias categoria) {
        this.categoria = categoria;
    }
    public getNome() {
        return this.nome;
    }
    public getPreco() {
        return this.preco;
    }
    public CadCategorias getCategoria() {
        return this.categoria;
    }
    public getQuantidade() {
        return this.quantidade;
    }
}