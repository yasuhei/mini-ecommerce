package br.com.yasuhei.miniecommerce.service;

import br.com.yasuhei.miniecommerce.application.port.in.BuscarProdutoUseCase;
import br.com.yasuhei.miniecommerce.application.port.in.ComprarProdutoUseCase;
import br.com.yasuhei.miniecommerce.dto.ItemRequest;
import br.com.yasuhei.miniecommerce.model.Pedido;
import br.com.yasuhei.miniecommerce.model.Produto;
import br.com.yasuhei.miniecommerce.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final BuscarProdutoUseCase buscarProdutoUseCase;
    private final ComprarProdutoUseCase comprarProdutoUseCase;

    public PedidoService(PedidoRepository pedidoRepository, BuscarProdutoUseCase buscarProdutoUseCase, ComprarProdutoUseCase comprarProdutoUseCase) {
        this.pedidoRepository = pedidoRepository;
        this.buscarProdutoUseCase = buscarProdutoUseCase;
        this.comprarProdutoUseCase = comprarProdutoUseCase;
    }


    @Transactional
    public Pedido criar(List<ItemRequest> itens) {
        Pedido pedido = new Pedido();
        for (ItemRequest item : itens) {
            Produto produto = comprarProdutoUseCase.comprar(item.produtoId(), item.quantidade());
            pedido.adicionarItem(produto.getId(), item.quantidade(), produto.getPreco());
        }
        return pedidoRepository.save(pedido);
    }
}
