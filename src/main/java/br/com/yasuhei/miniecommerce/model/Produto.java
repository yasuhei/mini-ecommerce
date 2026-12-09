package br.com.yasuhei.miniecommerce.model;

public class Produto {
    private Long id;
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;
    private Long versao;

    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public Produto(Long id, String nome, double preco, int quantidadeEmEstoque, Long versao) {
        this(nome, preco, quantidadeEmEstoque);
        this.id = id;
        this.versao = versao;
    }


    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public  int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }
    public Long getVersao() {
        return versao;
    }

    public  void removerDoEstoque(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        if (quantidade > quantidadeEmEstoque) {
            throw new IllegalArgumentException(
                    "Estoque insuficiente para remover " + quantidade
                            + " unidades de " + nome + ". Disponível: " + quantidadeEmEstoque);
        }
        quantidadeEmEstoque -= quantidade;
    }

    public void adicionarAoEstoque(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        quantidadeEmEstoque += quantidade;
    }

}
