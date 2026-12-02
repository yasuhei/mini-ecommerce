package br.com.yasuhei.miniecommerce.dto;

public record ProdutoRequest(String nome, double preco, int quantidadeEmEstoque) {
}
