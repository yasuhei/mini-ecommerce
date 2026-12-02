package br.com.yasuhei.miniecommerce.estudo;

import java.util.ArrayList;
import java.util.List;

public class SimulacaoConcorrencia {
    public static void main(String[] args) throws InterruptedException {
        ProdutoComLock produto = new ProdutoComLock("Camiseta", 29.99, 1000);

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            Thread t = new Thread(() -> {
                produto.removerDoEstoque(10);
            });
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Estoque final: " + produto.getQuantidadeEmEstoque());
    }
}