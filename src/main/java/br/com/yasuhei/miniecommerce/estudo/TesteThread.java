package br.com.yasuhei.miniecommerce.estudo;

import java.util.ArrayList;
import java.util.List;

public class TesteThread {
    public static void main(String[] args) throws InterruptedException {
        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            int numero = i;
            Thread t = new Thread(() -> {
                System.out.println("Thread " + numero + " executando");
            });
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Todas terminaram");
    }
}