package br.com.yasuhei.miniecommerce.estudo;

import java.net.http.HttpClient;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class TesteCargaCompra {
    public static void main(String[] args) throws InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        ExecutorService executor = Executors.newFixedThreadPool(20);
        AtomicInteger sucessos = new AtomicInteger();
        AtomicInteger falhas = new AtomicInteger();


        for (int i = 0; i < 200; i++) {
            executor.submit(() -> {
                try {
                    var request = java.net.http.HttpRequest.newBuilder()
                            .uri(new java.net.URI("http://localhost:8080/produtos/1/comprar"))
                            .header("Content-Type", "application/json")
                            .POST(java.net.http.HttpRequest.BodyPublishers.ofString("{\"quantidade\": 1}"))
                            .build();

                    boolean deuCerto = false;
                    int tentativas = 0;

                    while (tentativas < 20 && !deuCerto) {
                        var response = client.send(request, java.net.http.HttpResponse.BodyHandlers.ofString());
                        if (response.statusCode() == 200) {
                            deuCerto = true;
                        } else if (response.statusCode() != 409) {
                            break;
                        }
                        tentativas++;
                    }

                    if (deuCerto) {
                        sucessos.incrementAndGet();
                    } else {
                        falhas.incrementAndGet();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
        System.out.println("Terminou");
        System.out.println("Sucessos: " + sucessos.get() + ", Falhas: " + falhas.get());
    }
}