package br.com.yasuhei.miniecommerce.service;

import br.com.yasuhei.miniecommerce.ProdutoNaoEncontradoException;
import br.com.yasuhei.miniecommerce.model.Produto;
import br.com.yasuhei.miniecommerce.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository= repository;
    }

    @Transactional
    public Produto comprar(long id, int quantidade) {
        Produto produto = repository.buscarParaAtualizar(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
        produto.removerDoEstoque(quantidade);
        return produto;
    }
}
