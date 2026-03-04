package br.com.rocha.processador.api.listener;

import br.com.rocha.processador.api.entity.Pedido;

import br.com.rocha.processador.api.entity.enums.Status;
import br.com.rocha.processador.api.service.PedidoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PedidoListener {

    private final PedidoService pedidoService;

    public PedidoListener(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void salvarPedido(Pedido pedido) {

        pedidoService.salvarPedido(pedido);
        log.info("Salvando pedido: {}", pedido);
    }

}
