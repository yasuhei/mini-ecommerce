package br.com.yasuhei.miniecommerce.controller;

import br.com.yasuhei.miniecommerce.model.Produto;
import br.com.yasuhei.miniecommerce.ProdutoNaoEncontradoException;
import br.com.yasuhei.miniecommerce.dto.CompraRequest;
import br.com.yasuhei.miniecommerce.dto.ProdutoRequest;
import br.com.yasuhei.miniecommerce.repository.ProdutoRepository;
import br.com.yasuhei.miniecommerce.service.ProdutoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProdutoController {

    private final ProdutoRepository repository;
    private final ProdutoService produtoService;
    public ProdutoController(ProdutoRepository produtoRepository, ProdutoService produtoService) {
        this.repository = produtoRepository;
        this.produtoService = produtoService;
    }


    @GetMapping("/produtos")
    public List<Produto> listar() {
        return repository.findAll();
    }
    @GetMapping("/produtos/{id}")
    public Produto buscarPorId(@PathVariable long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProdutoNaoEncontradoException(id));
    }

    @PostMapping("/produtos")
    public Produto criar(@RequestBody ProdutoRequest request) {
        return repository.save(new Produto(request.nome(), request.preco(), request.quantidadeEmEstoque()));
    }
    @PostMapping("/produtos/{id}/comprar")
    public Produto comprar(@PathVariable long id, @RequestBody CompraRequest request) {
        return produtoService.comprar(id, request.quantidade());
    }

}
