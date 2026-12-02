package br.com.yasuhei.miniecommerce.estudo;

import java.util.concurrent.locks.ReentrantLock;

public class ProdutoComLock {
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public ProdutoComLock(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }
    private final ReentrantLock lock = new ReentrantLock();

    public void removerDoEstoque(int quantidade) {
        lock.lock();
        try {
            if (quantidade > quantidadeEmEstoque) {
                throw new IllegalArgumentException(
                        "Estoque insuficiente para remover " + quantidade
                                + " unidades de " + nome + ". Disponível: " + quantidadeEmEstoque);
            }
            quantidadeEmEstoque -= quantidade;
        } finally {
            lock.unlock();
        }
    }
}
