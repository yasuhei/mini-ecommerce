package br.com.yasuhei.miniecommerce.application.port.out;

import br.com.yasuhei.miniecommerce.model.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoRepositoryPort {
    Optional<Produto> buscarParaAtualizar(long id);
    Optional<Produto> buscarPorId(long id);
    Produto salvar(Produto produto);
    List<Produto> listarTodos();
}
