package br.com.yasuhei.miniecommerce.application.port.in;

import br.com.yasuhei.miniecommerce.model.Produto;

import java.util.List;

public interface ListarProdutosUseCase {
    List<Produto> listar();
}
