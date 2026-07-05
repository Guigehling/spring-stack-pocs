package com.example.ioc.component;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/**
 * Implementação responsável pelo envio de e-mails.
 *
 * @Component Informa ao Spring que esta classe deve ser registrada
 * como um Bean.
 * @Primary Como existem duas implementações de NotificationSender,
 * esta será escolhida automaticamente pelo Spring
 * quando alguém solicitar um NotificationSender.
 */
@Primary
@Component
public class EmailNotificationSender implements NotificationSender {

    public EmailNotificationSender() {
        System.out.println("[Spring] Bean criado -> EmailNotificationSender");
    }

    @Override
    public void send(String destination, String message) {
        System.out.println();
        System.out.println("========== EMAIL ==========");
        System.out.println("Destino : " + destination);
        System.out.println("Mensagem: " + message);
        System.out.println("===========================");
        System.out.println();
    }

}
