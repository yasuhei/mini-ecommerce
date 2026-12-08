package br.com.yasuhei.miniecommerce.model;

import br.com.yasuhei.miniecommerce.model.enums.StatusPedido;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class PedidoTest {

    @Test
    void deveCriarPedidoComStatusCriado() {
        Pedido pedido = new Pedido();

        assertEquals(StatusPedido.CRIADO, pedido.getStatus());
    }

    @Test
    void deveAdicionarItem() {
        Pedido pedido = new Pedido();

        pedido.adicionarItem(1L, 2, 10.0);

        assertEquals(1, pedido.getItens().size());
    }

    @Test
    void deveLancarExcecaoQuandoQuantidadeDoItemForZero() {
        Pedido pedido = new Pedido();

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> pedido.adicionarItem(1L, 0, 10.0));

        assertTrue(e.getMessage().contains("Quantidade deve ser maior que zero"));
    }
}