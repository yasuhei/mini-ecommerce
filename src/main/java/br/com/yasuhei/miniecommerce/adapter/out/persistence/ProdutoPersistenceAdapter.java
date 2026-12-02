package br.com.yasuhei.miniecommerce.adapter.out.persistence;

import br.com.yasuhei.miniecommerce.application.port.out.ProdutoRepositoryPort;
import br.com.yasuhei.miniecommerce.model.Produto;
import br.com.yasuhei.miniecommerce.repository.ProdutoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProdutoPersistenceAdapter implements ProdutoRepositoryPort {

    private final ProdutoRepository jpaRepository;

    public ProdutoPersistenceAdapter(ProdutoRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }


    @Override
    public Optional<Produto> buscarParaAtualizar(long id) {
        return jpaRepository.buscarParaAtualizar(id).map(ProdutoMapper::paraDominio);
    }

    @Override
    public Optional<Produto> buscarPorId(long id) {
        return jpaRepository.findById(id).map(ProdutoMapper::paraDominio);
    }

    @Override
    public Produto salvar(Produto produto) {
        return ProdutoMapper.paraDominio(jpaRepository.saveAndFlush(ProdutoMapper.paraEntidade(produto)));
    }

    @Override
    public List<Produto> listarTodos() {
        return jpaRepository.findAll().stream().map(ProdutoMapper::paraDominio).toList();
    }
}