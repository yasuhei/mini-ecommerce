package br.com.yasuhei.miniecommerce.controller;

import br.com.yasuhei.miniecommerce.application.port.in.BuscarProdutoUseCase;
import br.com.yasuhei.miniecommerce.application.port.in.ComprarProdutoUseCase;
import br.com.yasuhei.miniecommerce.application.port.in.CriarProdutoUseCase;
import br.com.yasuhei.miniecommerce.application.port.in.ListarProdutosUseCase;
import br.com.yasuhei.miniecommerce.model.Produto;
import br.com.yasuhei.miniecommerce.dto.CompraRequest;
import br.com.yasuhei.miniecommerce.dto.ProdutoRequest;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProdutoController {

    private final ComprarProdutoUseCase comprarProdutoService;
    private final ListarProdutosUseCase listarProdutosService;
    private final CriarProdutoUseCase criarProdutoUseCase;
    private final BuscarProdutoUseCase buscarProdutoUseCase;

    public ProdutoController(ComprarProdutoUseCase comprarProdutoService, ListarProdutosUseCase listarProdutosService, CriarProdutoUseCase criarProdutoUseCase, BuscarProdutoUseCase buscarProdutoUseCase) {
        this.comprarProdutoService = comprarProdutoService;
        this.listarProdutosService = listarProdutosService;
        this.criarProdutoUseCase = criarProdutoUseCase;
        this.buscarProdutoUseCase = buscarProdutoUseCase;
    }

    @GetMapping("/produtos")
    public List<Produto> listar() {
        return listarProdutosService.listar();
    }

    @GetMapping("/produtos/{id}")
    public Produto buscarPorId(@PathVariable long id) {
        return buscarProdutoUseCase.buscarProdutoPorId(id);
    }

    @PostMapping("/produtos")
    public Produto criar(@RequestBody ProdutoRequest request) {
        return criarProdutoUseCase.criar(request.nome(), request.preco(), request.quantidadeEmEstoque());
    }

    @PostMapping("/produtos/{id}/comprar")
    public Produto comprar(@PathVariable long id, @RequestBody CompraRequest request) {
        return comprarProdutoService.comprar(id, request.quantidade());
    }

}
