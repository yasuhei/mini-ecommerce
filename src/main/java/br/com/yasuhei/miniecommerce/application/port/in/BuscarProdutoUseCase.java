package br.com.yasuhei.miniecommerce.application.port.in;

import br.com.yasuhei.miniecommerce.model.Produto;

public interface BuscarProdutoUseCase {
    Produto buscarProdutoPorId(long id);
}
