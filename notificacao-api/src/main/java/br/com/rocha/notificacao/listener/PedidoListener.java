package br.com.rocha.notificacao.listener;

import br.com.rocha.notificacao.entity.Pedido;
import br.com.rocha.notificacao.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PedidoListener {

    private final EmailService emailService;

    public PedidoListener(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void enviarNotificacao(Pedido pedido) {
        log.info("Recebendo pedido: {}", pedido);
        // Simula o envio de notificação (pode ser um email, SMS, etc.)

        if(pedido.getValorTotal() > 1000) {
            throw new RuntimeException("Valor total do pedido excede o limite permitido para envio de notificação.");
        }

        this.emailService.enviarEmail(pedido);
        log.info("Enviando notificação para o cliente: {}", pedido.toString());
    }

}
