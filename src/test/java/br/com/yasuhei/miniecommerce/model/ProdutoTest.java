package br.com.yasuhei.miniecommerce.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProdutoTest {

    @Test
    void deveRemoverDoEstoque() {
        Produto produto = new Produto("Produto Teste", 10.0, 5);
        produto.removerDoEstoque(3);
        assertEquals(2, produto.getQuantidadeEmEstoque());
    }

    @Test
    void deveLancarExcecaoQuandoEstoqueInsuficiente() {
        Produto produto = new Produto("Produto Teste", 10.0, 5);
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> {
            produto.removerDoEstoque(10);
        });
    }

    @Test
    void deveLancarExcecaoQuandoQuantidadeForZero() {
        Produto produto = new Produto("Produto Teste", 10.0, 5);
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> {
            produto.removerDoEstoque(0);
        });
    }
    @Test
    void deveLancarExcecaoQuandoQuantidadeForNegativa() {
        Produto produto = new Produto("Produto Teste", 10.0, 5);
        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> {
            produto.removerDoEstoque(-1);
        });
    }

    @Test
    void deveManterEstoqueQuandoRemocaoFalha() {
        Produto produto = new Produto("Produto Teste", 10.0, 5);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> produto.removerDoEstoque(10));

        assertEquals(5, produto.getQuantidadeEmEstoque());
        assertTrue(e.getMessage().contains("Estoque insuficiente"));
    }

    @Test
    void devePermitirRemoverTodoOEstoque() {
        Produto produto = new Produto("Produto Teste", 10.0, 5);

        produto.removerDoEstoque(5);

        assertEquals(0, produto.getQuantidadeEmEstoque());
    }
}
