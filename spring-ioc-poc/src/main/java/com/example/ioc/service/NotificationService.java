package com.example.ioc.service;

import com.example.ioc.component.NotificationSender;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável por enviar notificações.
 * <p>
 * Observe que esta classe NÃO cria um NotificationSender.
 * <p>
 * Ela apenas informa ao Spring que precisa de um.
 * <p>
 * O Spring irá:
 * <p>
 * 1 - Encontrar uma implementação de NotificationSender
 * 2 - Criar essa implementação
 * 3 - Injetá-la automaticamente neste construtor
 * <p>
 * Isso é Dependency Injection.
 */
@Service
public class NotificationService {

    private final NotificationSender notificationSender;

    public NotificationService(NotificationSender notificationSender) {
        System.out.println("[Spring] Bean criado -> NotificationService");
        this.notificationSender = notificationSender;
    }

    public void sendOrderCreated(String email, Long orderId) {
        notificationSender.send(email, "Seu pedido #" + orderId + " foi criado com sucesso!");
    }

}
