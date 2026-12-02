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
        return jpaRepository.buscarParaAtualizar(id);
    }

    @Override
    public Optional<Produto> buscarPorId(long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Produto salvar(Produto produto) {
        return jpaRepository.save(produto);
    }

    @Override
    public List<Produto> listarTodos() {
        return jpaRepository.findAll();
    }

    // implemente os outros três métodos delegando para o jpaRepository
    // (findById, save, findAll)
}