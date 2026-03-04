package br.com.rocha.notificacao.service;

import br.com.rocha.notificacao.entity.Pedido;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarEmail(Pedido pedido) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("pedido-api@company.com");
        message.setTo(pedido.getEmailNotificacao());
        message.setSubject("Novo Pedido Recebido");
        message.setText("Olá " + pedido.getCliente() + ",\n\n" +
                "Recebemos seu pedido com ID: " + pedido.getId() + ".\n" +
                "Valor Total: R$ " + pedido.getValorTotal() + "\n\n" +
                "Obrigado por comprar conosco!");
        mailSender.send(message);
    }

}
