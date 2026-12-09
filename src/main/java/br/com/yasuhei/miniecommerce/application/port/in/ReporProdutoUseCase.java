package br.com.yasuhei.miniecommerce.application.port.in;

import br.com.yasuhei.miniecommerce.model.Produto;

public interface ReporProdutoUseCase {
    Produto repor(long id, int quantidade);
}
