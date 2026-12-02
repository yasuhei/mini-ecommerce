package br.com.yasuhei.miniecommerce.application.port.in;

import br.com.yasuhei.miniecommerce.model.Produto;

public interface ComprarProdutoUseCase {
    Produto comprar(long id, int quantidade);
}
