package br.com.yasuhei.miniecommerce.service;

import br.com.yasuhei.miniecommerce.ProdutoNaoEncontradoException;
import br.com.yasuhei.miniecommerce.application.port.in.*;
import br.com.yasuhei.miniecommerce.application.port.out.ProdutoRepositoryPort;
import br.com.yasuhei.miniecommerce.model.Produto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService implements ComprarProdutoUseCase, ListarProdutosUseCase, BuscarProdutoUseCase, CriarProdutoUseCase, ReporProdutoUseCase {

    private final ProdutoRepositoryPort repository;

    public ProdutoService(ProdutoRepositoryPort repository) {
        this.repository = repository;
    }

    @Transactional
    @Override
    public Produto comprar(long id, int quantidade) {
        Produto produto = repository.buscarParaAtualizar(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
        produto.removerDoEstoque(quantidade);
        return repository.salvar(produto);
    }

    @Override
    public List<Produto> listar() {
        return repository.listarTodos();
    }

    @Override
    public Produto buscarProdutoPorId(long id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
    }
    @Override
    public Produto criar(String nome, double preco, int quantidade) {
        return repository.salvar(new Produto(nome, preco, quantidade));
    }

    @Transactional
    @Override
    public Produto repor(long id, int quantidade) {
        Produto produto = repository.buscarParaAtualizar(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
        produto.adicionarAoEstoque(quantidade);
        return repository.salvar(produto);
    }
}
