package br.com.yasuhei.miniecommerce.adapter.out.persistence;

import br.com.yasuhei.miniecommerce.model.Produto;

public class ProdutoMapper {


    static Produto paraDominio(ProdutoEntity produtoEntity) {
        return new Produto(produtoEntity.getId(), produtoEntity.getNome(), produtoEntity.getPreco(),
                produtoEntity.getQuantidade(), produtoEntity.getVersao());

    }

    static ProdutoEntity paraEntidade(Produto produto) {
        ProdutoEntity produtoEntity = new ProdutoEntity();
        produtoEntity.setId(produto.getId());
        produtoEntity.setNome(produto.getNome());
        produtoEntity.setPreco(produto.getPreco());
        produtoEntity.setQuantidade(produto.getQuantidadeEmEstoque());
        produtoEntity.setVersao(produto.getVersao());
        return produtoEntity;
    }
}
