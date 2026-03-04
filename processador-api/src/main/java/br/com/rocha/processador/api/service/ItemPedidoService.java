package br.com.rocha.processador.api.service;
import br.com.rocha.processador.api.entity.ItemPedido;
import br.com.rocha.processador.api.entity.Pedido;
import br.com.rocha.processador.api.repository.ItemPedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;

    public ItemPedidoService(ItemPedidoRepository itemPedidoRepository) {
        this.itemPedidoRepository = itemPedidoRepository;
    }

    public List<ItemPedido> save(List<ItemPedido> itens) {
        return itemPedidoRepository.saveAll(itens);
    }

    public void save(ItemPedido item) {
        itemPedidoRepository.save(item);
    }

    public void updatedItemPedido(List<ItemPedido> itens, Pedido pedido) {
        itens.forEach(
                item -> {
                    item.setPedido(pedido);
                    itemPedidoRepository.save(item);
                }
        );
    }
}
