package br.com.yasuhei.miniecommerce.estudo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TesteArrayList {
    public static void main(String[] args) throws InterruptedException {
        List<Integer> lista = Collections.synchronizedList(new ArrayList<>());
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 10000; i++) {
            int numero = i;
            executor.submit(() -> lista.add(numero));
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Tamanho da lista: " + lista.size());
    }
}
