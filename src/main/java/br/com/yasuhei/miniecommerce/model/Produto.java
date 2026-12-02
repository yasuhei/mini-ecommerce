package br.com.yasuhei.miniecommerce.model;

import jakarta.persistence.*;
@Entity
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;



    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }
    @Version
    private Long versao;
    protected  Produto() {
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


}
