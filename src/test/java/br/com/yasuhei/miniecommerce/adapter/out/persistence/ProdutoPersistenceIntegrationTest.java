package br.com.yasuhei.miniecommerce.adapter.out.persistence;

import br.com.yasuhei.miniecommerce.model.Produto;
import br.com.yasuhei.miniecommerce.service.ProdutoService;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ProdutoPersistenceIntegrationTest {

    @Autowired
    private ProdutoService service;

    @Autowired
    private EntityManager entityManager;

    @Test
    void devePersistirCompraEManterIdentidadeDoProduto() {
        Produto criado = service.criar("Produto de integração", 10.0, 5);
        assertNotNull(criado.getId());
        assertNotNull(criado.getVersao());

        Produto comprado = service.comprar(criado.getId(), 2);
        assertEquals(criado.getId(), comprado.getId());
        assertEquals(3, comprado.getQuantidadeEmEstoque());
        assertTrue(comprado.getVersao() > criado.getVersao());

        entityManager.clear();
        Produto consultado = service.buscarProdutoPorId(criado.getId());
        assertEquals(criado.getId(), consultado.getId());
        assertEquals(3, consultado.getQuantidadeEmEstoque());
        assertEquals(comprado.getVersao(), consultado.getVersao());
    }
}
