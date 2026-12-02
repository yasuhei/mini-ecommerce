package br.com.yasuhei.miniecommerce.service;

import br.com.yasuhei.miniecommerce.ProdutoNaoEncontradoException;
import br.com.yasuhei.miniecommerce.application.port.out.ProdutoRepositoryPort;
import br.com.yasuhei.miniecommerce.model.Produto;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProdutoServiceTest {

    static class RepositoryFalso implements ProdutoRepositoryPort {
        private final Map<Long, Produto> dados = new HashMap<>();
        private Produto salvo;

        void guardar(long id, Produto produto) {
            dados.put(id, produto);
        }

        @Override
        public Optional<Produto> buscarParaAtualizar(long id) {
            return Optional.ofNullable(dados.get(id));
        }

        @Override
        public Optional<Produto> buscarPorId(long id) {
            return Optional.ofNullable(dados.get(id));
        }

        @Override
        public Produto salvar(Produto produto) {
            salvo = produto;
            return produto;
        }

        @Override
        public List<Produto> listarTodos() {
            return new ArrayList<>(dados.values());
        }
    }

    @Test
    void deveComprarProdutoExistente() {
        RepositoryFalso repository = new RepositoryFalso();
        repository.guardar(1L, new Produto("Camiseta", 29.99, 10));
        ProdutoService service = new ProdutoService(repository);

        Produto resultado = service.comprar(1L, 3);

        assertEquals(7, resultado.getQuantidadeEmEstoque());
        assertEquals(resultado, repository.salvo);
    }

    @Test
    void deveLancarExcecaoQuandoProdutoNaoExiste() {
        RepositoryFalso repository = new RepositoryFalso();
        ProdutoService service = new ProdutoService(repository);

        assertThrows(ProdutoNaoEncontradoException.class,
                () -> service.comprar(999L, 1));
    }

    @Test
    void deveLancarExcecaoQuandoEstoqueInsuficiente() {
        RepositoryFalso repository = new RepositoryFalso();
        repository.guardar(1L, new Produto("Camiseta", 29.99, 5));
        ProdutoService service = new ProdutoService(repository);

        assertThrows(IllegalArgumentException.class,
                () -> service.comprar(1L, 10));
    }
}