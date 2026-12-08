package src.modelo.classes;

public class Produto {
    private String nome;
    private double preco;
    private Categoria categoria;
    public Produto(String nome, double preco, Categoria categoria) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
    }
    public String getNome(){
        return this.nome;
    }
    public double getPreco() {
        return this.preco;
    }
    public Categoria getCategoria() {
        return this.categoria;
    }
    @Override
    public String toString() {
        return "{Produto: " + this.nome + ", Preço: " + this.preco + ", Categoria: " + this.categoria;
    }
}