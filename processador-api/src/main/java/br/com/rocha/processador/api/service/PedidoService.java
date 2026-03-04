package br.com.rocha.processador.api.service;

import br.com.rocha.processador.api.entity.ItemPedido;
import br.com.rocha.processador.api.entity.Pedido;
import br.com.rocha.processador.api.entity.enums.Status;
import br.com.rocha.processador.api.repository.PedidoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoService produtoService;
    private final ItemPedidoService itemPedidoService;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProdutoService produtoService,
                         ItemPedidoService itemPedidoService) {
        this.produtoService = produtoService;
        this.itemPedidoService = itemPedidoService;
        this.pedidoRepository = pedidoRepository;
    }

    public void salvarPedido(Pedido pedido) {
        produtoService.save(pedido.getItens());
        pedido.setStatus(Status.PROCESSADO);
        List<ItemPedido> itens = itemPedidoService.save(pedido.getItens());
        pedidoRepository.save(pedido);
        itemPedidoService.updatedItemPedido(itens, pedido);
        log.info("Pedido salvo com sucesso: {}", pedido.getId());
    }
}
