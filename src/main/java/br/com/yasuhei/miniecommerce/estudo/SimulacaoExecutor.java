package br.com.yasuhei.miniecommerce.estudo;

import br.com.yasuhei.miniecommerce.model.Produto;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SimulacaoExecutor {
    public static void main(String[] args) throws InterruptedException {
        Produto produto = new Produto("Camiseta", 29.99, 1000);

        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 100; i++) {
            executor.submit(() -> produto.removerDoEstoque(10));
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Estoque final: " + produto.getQuantidadeEmEstoque());
    }
}
