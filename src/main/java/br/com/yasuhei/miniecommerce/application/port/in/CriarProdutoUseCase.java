package br.com.yasuhei.miniecommerce.application.port.in;

import br.com.yasuhei.miniecommerce.model.Produto;

public interface CriarProdutoUseCase {
    Produto criar(String nome, double preco, int quantidade);
}
